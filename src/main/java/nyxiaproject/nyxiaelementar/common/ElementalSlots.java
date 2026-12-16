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

package nyxiaproject.nyxiaelementar.common;

import top.theillusivec4.curios.api.common.DropRule;

import java.util.Locale;

public enum ElementalSlots {
    ELEMENTAL(10,DropRule.ALWAYS_KEEP,"Slot Elemental");
    public final int ORDER;
    public final DropRule DROOP;
    public final String NAME_PTBR;
    public final String ID;
    ElementalSlots(int order, DropRule droop,String name_ptbr){
        this.ORDER = order;
        this.DROOP = droop;
        this.NAME_PTBR = name_ptbr;
        this.ID = name().toLowerCase();
    }

}
