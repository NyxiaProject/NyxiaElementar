package nyxiaproject.nyxiaelementar.common;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;


public class Global {
    public static final String MOD_ID = "nyxia_elementar";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static void info(String message){
        LOGGER.info(message);
    }
    public static void debug(String message){
        LOGGER.debug(message);
    }
    public static void error(String message){
        LOGGER.error(message);
    }
}
