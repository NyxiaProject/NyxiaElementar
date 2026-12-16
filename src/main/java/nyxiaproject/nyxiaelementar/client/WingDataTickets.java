/*
 * Copyright (c) 2026 Nyxia SMP / Gabriel Synapse
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * É PROIBIDA a remoção ou alteração deste aviso de direitos autorais e dos créditos do autor original em qualquer cópia, modificação ou redistribuição deste código-fonte.
 *
 * Licenciado sob a Licença MIT.
 */

package nyxiaproject.nyxiaelementar.client;

import com.geckolib.animation.state.AnimationTest;
import com.geckolib.constant.dataticket.DataTicket;
import nyxiaproject.nyxiaelementar.client.model.WingGeoAnimatable;

public enum WingDataTickets {
    IS_MOVING,IS_FLY,IS_IDLE;
    private DataTicket<Boolean> DATATICKET;
    WingDataTickets(){
    }
    private void create(){
        this.DATATICKET = DataTicket.create(this.name(),Boolean.class);
    }
    public DataTicket<Boolean> getValue(){
        if(this.DATATICKET == null){
            this.create();
        }
        return this.DATATICKET;
    }
    public boolean test(AnimationTest<WingGeoAnimatable> test){
        return test.renderState().getOrDefaultGeckolibData(this.getValue(),false);
    }
    public static void register(){
        for(WingDataTickets wingDataTicket:WingDataTickets.values()){
            wingDataTicket.create();
        }
    }
}
