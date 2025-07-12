package xmlex.jsc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;

import javolution.text.TextBuilder;

public abstract class BaseReceivablePacket <T extends ISocketClientListener> implements Runnable {

	protected T _client;
	protected ByteBuffer _buf;
	
	public void setClient(T client)
	{
		_client = client;
	}

	public T getClient()
	{
		return _client;
	}
	
	public void setByteBuffer(ByteBuffer buf){
		_buf = buf;
	}
	
	protected ByteBuffer getByteBuffer(){
		return _buf;
	}
	
	protected void readB(byte[] dst) {
		getByteBuffer().get(dst);
	}

	protected void readB(byte[] dst, int offset, int len) {
		getByteBuffer().get(dst, offset, len);
	}

	protected int readC() {
		return getByteBuffer().get() & 0xFF;
	}
	protected boolean readC(int c) {
		int val = getByteBuffer().get() & 0xFF;
		return (val == c?true:false);
	}

	protected int readH() {
		return getByteBuffer().getShort() & 0xFFFF;
	}
	protected boolean readH(int c) {
		int val = getByteBuffer().getShort() & 0xFFFF;
		return (val == c?true:false);
	}

	protected int readD() {
		return getByteBuffer().getInt();
	}

	protected long readQ() {
		return getByteBuffer().getLong();
	}

	protected double readF() {
		return getByteBuffer().getDouble();
	}
	
	protected String readS() {
		TextBuilder tb = TextBuilder.newInstance();
		char ch;
		ByteBuffer buf = getByteBuffer();

		while ((ch = buf.getChar()) != 0)
			tb.append(ch);
		String str = tb.toString();
		TextBuilder.recycle(tb);
		return str;
	}

	/**
	 * Reads a fixed length string.
	 *
	 * @return the string
	 * @throws IndexOutOfBoundsException if {@code readableBytes} is less than {@code 2 + String.length * 2}
	 */
	public String readString() {
		final TextBuilder sb = TextBuilder.newInstance();
		final int stringLength = readH();
		if ((stringLength * 2) > _buf.remaining()) {
			throw new IndexOutOfBoundsException("readerIndex(" + _buf.position() + ") + length(" + (stringLength * 2) + ") exceeds writerIndex(" + _buf.position() + "): " + _buf);
		}
		for (int i = 0; i < stringLength; i++) {
			sb.append(Character.toChars(_buf.getChar()));
		}
		return sb.toString();
	}

	public abstract void read();
	public abstract void excecute();
	
	public void run() {
		try{
			excecute();
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}

}
