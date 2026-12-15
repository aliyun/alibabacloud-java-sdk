// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.anytrans20250707.models;

import com.aliyun.tea.*;

public class CacheTranslateRequest extends TeaModel {
    @NameInMap("model")
    public String model;

    @NameInMap("operation")
    public String operation;

    @NameInMap("srcText")
    public String srcText;

    @NameInMap("tgtLang")
    public String tgtLang;

    @NameInMap("tgtText")
    public String tgtText;

    @NameInMap("workspaceId")
    public String workspaceId;

    public static CacheTranslateRequest build(java.util.Map<String, ?> map) throws Exception {
        CacheTranslateRequest self = new CacheTranslateRequest();
        return TeaModel.build(map, self);
    }

    public CacheTranslateRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public CacheTranslateRequest setOperation(String operation) {
        this.operation = operation;
        return this;
    }
    public String getOperation() {
        return this.operation;
    }

    public CacheTranslateRequest setSrcText(String srcText) {
        this.srcText = srcText;
        return this;
    }
    public String getSrcText() {
        return this.srcText;
    }

    public CacheTranslateRequest setTgtLang(String tgtLang) {
        this.tgtLang = tgtLang;
        return this;
    }
    public String getTgtLang() {
        return this.tgtLang;
    }

    public CacheTranslateRequest setTgtText(String tgtText) {
        this.tgtText = tgtText;
        return this;
    }
    public String getTgtText() {
        return this.tgtText;
    }

    public CacheTranslateRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
