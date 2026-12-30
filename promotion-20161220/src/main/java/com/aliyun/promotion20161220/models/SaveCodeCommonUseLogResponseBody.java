// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class SaveCodeCommonUseLogResponseBody extends TeaModel {
    @NameInMap("code")
    public String code;

    @NameInMap("data")
    public Boolean data;

    @NameInMap("msg")
    public String msg;

    public static SaveCodeCommonUseLogResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SaveCodeCommonUseLogResponseBody self = new SaveCodeCommonUseLogResponseBody();
        return TeaModel.build(map, self);
    }

    public SaveCodeCommonUseLogResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SaveCodeCommonUseLogResponseBody setData(Boolean data) {
        this.data = data;
        return this;
    }
    public Boolean getData() {
        return this.data;
    }

    public SaveCodeCommonUseLogResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

}
