package fw.connection;

public class LoginResult
{
	public boolean ok=false;
	public String login;
	public int loginId1=0, loginId2=0;
	public int playId1=0, playId2=0;
	public Host host=null;	 
	public String motivo=null;

	@Override
	public String toString() {
		return "LoginResult{" +
				"ok=" + ok +
				", login='" + login + '\'' +
				", loginId1=" + loginId1 +
				", loginId2=" + loginId2 +
				", playId1=" + playId1 +
				", playId2=" + playId2 +
				", host=" + host +
				", motivo='" + motivo + '\'' +
				'}';
	}
}
