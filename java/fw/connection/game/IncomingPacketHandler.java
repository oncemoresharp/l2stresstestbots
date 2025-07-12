package fw.connection.game;

import fw.connection.GameConnection;
import fw.connection.IPacketHandler;
import fw.connection.game.serverpackets.AcquireSkillList;
import fw.connection.game.serverpackets.CharCreateFail;
import fw.connection.game.serverpackets.CharCreateOk;
import fw.connection.game.serverpackets.CharSelectInfo;
import fw.connection.game.serverpackets.CharSelected;
import fw.connection.game.serverpackets.DeleteObject;
import fw.connection.game.serverpackets.Die;
import fw.connection.game.serverpackets.ExAutoPlaySettings;
import fw.connection.game.serverpackets.ExFishingEnd;
import fw.connection.game.serverpackets.ExFishingHpRegen;
import fw.connection.game.serverpackets.ExFishingStart;
import fw.connection.game.serverpackets.ExFishingStartCombat;
import fw.connection.game.serverpackets.ExSendManorList;
import fw.connection.game.serverpackets.ExTeleportToLocationActivate;
import fw.connection.game.serverpackets.ItemList;
import fw.connection.game.serverpackets.KeyPacket;
import fw.connection.game.serverpackets.LoginFail;
import fw.connection.game.serverpackets.AbnormalStatusUpdate;
import fw.connection.game.serverpackets.MoveToLocation;
import fw.connection.game.serverpackets.MoveToPawn;
import fw.connection.game.serverpackets.NewCharacterFail;
import fw.connection.game.serverpackets.NewCharacterSuccess;
import fw.connection.game.serverpackets.NpcInfo;
import fw.connection.game.serverpackets.RestartResponse;
import fw.connection.game.serverpackets.Revive;
import fw.connection.game.serverpackets.ShortCutInit;
import fw.connection.game.serverpackets.SkillList;
import fw.connection.game.serverpackets.TargetSelected;
import fw.connection.game.serverpackets.TargetUnselected;
import fw.connection.game.serverpackets.UserInfo;
import fw.connection.game.serverpackets.ValidateLocation;
import fw.game.StressTestBot;
import xmlex.jsc.BaseReceivablePacket;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class IncomingPacketHandler implements IPacketHandler<GameConnection> {

    private static final Logger _log = Logger.getLogger(IncomingPacketHandler.class.getName());
    public static boolean TEST = false;

    public static List<Integer> _ignorePackets = new ArrayList<>();

    static {
        _ignorePackets.add(0x27); // SocialAction
    }

    public BaseReceivablePacket<GameConnection> handlePacket(ByteBuffer buf, GameConnection client) {

        BaseReceivablePacket<GameConnection> msg = null;
        int id = buf.get() & 0xFF;
        if (_ignorePackets.contains(id)) {
            return null;
        }
        switch (client.getState()) {
            case CONNECTED:
                switch (id) {
                    case 0x0a:
                        msg = new LoginFail();
                        break;
                    case 0x2e:
                        msg = new KeyPacket();
                        break;
                    case 0x09:
                        msg = new CharSelectInfo();
                        client.setState(CLIENT_STATE.AUTHED);
                        break;
                    default:
                        System.out.println("[CONNECTED]Read unknown packet: 0x" + Integer.toHexString(id) + " State CONNECTED");
                        break;
                }
                break;
            case AUTHED:
                switch (id) {
                    case 0x09:
                        msg = new CharSelectInfo();
                        break;
                    case 0x0D:
                        msg = new NewCharacterSuccess();
                        break;
                    case 0x0E:
                        msg = new NewCharacterFail();
                        break;
                    case 0x0F:
                        msg = new CharCreateOk();
                        break;
                    case 0x10:
                        msg = new CharCreateFail();
                        break;
                    case 0x0C:
//                        msg = new CharInfo();
                        break;
                    case 0x0B:
                        msg = new CharSelected();
                        client.setState(CLIENT_STATE.IN_GAME);
                        break;
                    case 0xFE: {
                        int subid = buf.getShort() & 0xFFFF;
                        switch (subid) {
                            case 0x1B:
                                msg = new ExSendManorList();
                                break;
                            default:
                                _log.info("[AUTHED] uncknow sub packet(0xFE): 0x" + Integer.toHexString(subid));
                                break;
                        }
                    }
                }
                break;
            case IN_GAME:
                switch (id) {
                    case 0x00:
                        msg = new Die();
                        break;
                    case 0x01:
                        msg = new Revive();
                        break;
                    case 0x09:
                        msg = new CharSelectInfo();
                        client.setState(CLIENT_STATE.AUTHED);
                        break;
                    case 0x2F:
                        msg = new MoveToLocation();
                        break;
                    case 0x32:
                        msg = new UserInfo();
                        break;
                    case 0x08:
                        msg = new DeleteObject();
                        break;
                    case 0x0C:
				        msg = new NpcInfo();
                        break;
                    case 0x11:
                        msg = new ItemList();
                        break;
                    case 0x45:
                        msg = new ShortCutInit();
                        break;
                    case 0x23:
                        msg = new TargetSelected();
                        break;
                    case 0x24:
                        msg = new TargetUnselected();
                        break;
                    case 0x5F:
                        msg = new SkillList();
                        break;
                    case 0x71:
                        msg = new RestartResponse();
                        break;
                    case 0x72:
                        msg = new MoveToPawn();
                        break;
                    case 0x79:
                        msg = new ValidateLocation();
                        break;
                    case 0x85:
                        msg = new AbnormalStatusUpdate();
                        break;
                    case 0x90:
                        msg = new AcquireSkillList();
                        break;
                    case 0xFE:
                        int subid = buf.getShort() & 0xFFFF;
                        switch (subid) {
                            case 0x13:
                                msg = new ExFishingStart();
                                break;
                            case 0x14:
                                msg = new ExFishingEnd();
                                break;
                            case 0x15:
                                msg = new ExFishingStartCombat();
                                break;
                            case 0x16:
                                msg = new ExFishingHpRegen();
                                break;
                            case 0x22:
//                                System.out.println("ExSendManorList");
                                break;
                            case 0x14A:
                                msg = new ExTeleportToLocationActivate();
                                break;
                            case 0x21F:
                                msg = new ExAutoPlaySettings();
                                break;
                            default:
                                //System.out.println("Uncknow subpacket(IN_GAME[0xFE]): 0x"+ Integer.toHexString(subid));
                                break;
                        }
                        break;
                    default:
                        //System.out.println("Uncknow packet(IN_GAME): 0x"+ Integer.toHexString(id));
                        break;
                }
                break;
        }

        if (msg != null) {
            if (StressTestBot.ENABLE_PACKET_LOG) {
                if (client.getGameEngine().getActiveChar() != null) {
                    _log.info(("[GS -> C("+ client.getGameEngine().getActiveChar().getName() +")]: " + msg.getClass().getSimpleName()));
                } else {
                    _log.info(("[GS -> C(null)]: " + msg.getClass().getSimpleName()));
//                    _log.info("[null char][R] " + msg.getClass().getSimpleName());
                }
            }
        }
        return msg;
    }

}
