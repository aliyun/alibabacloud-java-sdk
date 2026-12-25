// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class DownloadControlMatchExpressionCondition extends TeaModel {
    @NameInMap("EleId")
    public String eleId;

    @NameInMap("EleItemNo")
    public String eleItemNo;

    @NameInMap("EleName")
    public String eleName;

    @NameInMap("Key")
    public String key;

    @NameInMap("Operate")
    public String operate;

    @NameInMap("ValStr")
    public String valStr;

    @NameInMap("ValType")
    public String valType;

    public static DownloadControlMatchExpressionCondition build(java.util.Map<String, ?> map) throws Exception {
        DownloadControlMatchExpressionCondition self = new DownloadControlMatchExpressionCondition();
        return TeaModel.build(map, self);
    }

    public DownloadControlMatchExpressionCondition setEleId(String eleId) {
        this.eleId = eleId;
        return this;
    }
    public String getEleId() {
        return this.eleId;
    }

    public DownloadControlMatchExpressionCondition setEleItemNo(String eleItemNo) {
        this.eleItemNo = eleItemNo;
        return this;
    }
    public String getEleItemNo() {
        return this.eleItemNo;
    }

    public DownloadControlMatchExpressionCondition setEleName(String eleName) {
        this.eleName = eleName;
        return this;
    }
    public String getEleName() {
        return this.eleName;
    }

    public DownloadControlMatchExpressionCondition setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public DownloadControlMatchExpressionCondition setOperate(String operate) {
        this.operate = operate;
        return this;
    }
    public String getOperate() {
        return this.operate;
    }

    public DownloadControlMatchExpressionCondition setValStr(String valStr) {
        this.valStr = valStr;
        return this;
    }
    public String getValStr() {
        return this.valStr;
    }

    public DownloadControlMatchExpressionCondition setValType(String valType) {
        this.valType = valType;
        return this;
    }
    public String getValType() {
        return this.valType;
    }

}
