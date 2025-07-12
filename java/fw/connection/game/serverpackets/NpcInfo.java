package fw.connection.game.serverpackets;

import fw.game.model.instances.L2NpcInstance;

public class NpcInfo extends L2GameServerPacket {

	private L2NpcInstance _npc;
	
	@Override
	public void read() {
		int objectId = readD();
		_npc = getClient().getGameEngine().getWorld().getOrCreateNpc(objectId);
		readC();
		int _size = readH();
		boolean[] _masks = new boolean[_size + 1];
		byte[] _mask = new byte[5];
		readB(_mask);

		for (int i = 0; i < _size; i++) {
			_masks[i] = (_mask[i >> 3] & DEFAULT_FLAG_ARRAY[i & 7]) != 0;
//			System.out.println("masks[" + i + "]: " + _masks[i]);
		}

		int initSize = readC();
		if (_masks[1]) {
			int attackable = readC();
			_npc.setIsAttackable(attackable == 1);
		}

		if (_masks[2]) {
			long relation = readQ();
		}

		if (_masks[3]) {
			String title = readString();
			_npc.setTitle(title);
		}

		int blockSize = readH();
		if (_masks[0]) {
			int npcId = readD();
			_npc.setNpcId(npcId - 1000000);
		}

		if (_masks[4]) {
			int x = readD();
			int y = readD();
			int z = readD();
			_npc.setXYZ(x, y, z);
		}

		if (_masks[5]) {
			int heading = readD();
			_npc.setHeading(heading);
		}

//		if (_masks[6]) {
//			readD();
//		}
//
//		if (_masks[7]) {
//			int pAtkSpd = readD();
//			int mAtkSpd = readD();
//		}
//
//		if (_masks[8]) {
//			double moveSpdMul = readF();
//			double attackSpdMul = readF();
//		}
//
//		if (_masks[9]) {
//			int rightHand = readD();
//			int armorId = readD();
//			int leftHand = readD();
//
////			_npc.setRHandId(rightHand);
////			_npc.setLHandId(leftHand);
//		}

//		if (_masks[10]) {
//			boolean isAlive = readC() == 1;
//		}
//
//		if (_masks[11]) {
//			boolean isRunning = readC() == 1;
////			_npc.setRunning(isRunning);
//		}
//
//		if (_masks[12]) {
//			readC();
//		}

//		if (_masks[13]) {
//			int team = readC();
//		}
//
//		if (_masks[14]) {
//			int effect = readD();
//		}
//
//		if (_masks[15]) {
//			int isFlying = readC();
//		}
//
//		// CLONE
//		if (_masks[16]) {
//			int cloneObjId = readD();
//		}

//		if (_masks[17]) {
//			readD();
//		}
//
//		if (_masks[18]) {
//			readD();
//		}
//
//		if (_masks[19]) {
//			readD();
//		}

//		if (_masks[20]) {
//			int currentHp = readD();
//			System.out.println("currentHp: " + currentHp);
//			_npc.setCurrentHp(currentHp);
//		}

//		if (_masks[21]) {
//			int currentMp = readD();
//			System.out.println("currentMp: " + currentMp);
//			_npc.setCurrentMp(currentMp);
//		}

//		if (_masks[22]) {
//			int maxHP = readD();
//			_npc.setMaxHp(maxHP);
//		}
//
//		if (_masks[23]) {
//			int maxMP = readD();
//			_npc.setMaxMp(maxMP);
//		}

//		if (_masks[24]) {
//			int summoned = readC();
//		}

//		if (_masks[25]) {
//			readD();
//			readD();
//		}
//
//		if (_masks[26]) {
//			String name = "NPC_" + _npc.getObjectId();
//			try {
//				name = readS();
//				_npc.setName(name);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		}

//		if (_masks[27]) {
//			int npcStringId = readD();
//		}
//
//		if (_masks[28]) {
//			int titleStringId = readD();
//		}

		while (_buf.remaining() > 0) {
			_buf.get();
		}
	}

	@Override
	public void excecute() {

	}

}
