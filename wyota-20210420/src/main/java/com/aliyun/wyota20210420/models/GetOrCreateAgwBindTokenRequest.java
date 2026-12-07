// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetOrCreateAgwBindTokenRequest extends TeaModel {
    /**
     * <p>The main business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    /**
     * <p>The ID of the terminal group.</p>
     * 
     * <strong>example:</strong>
     * <p>tg-example</p>
     */
    @NameInMap("TerminalGroupId")
    public String terminalGroupId;

    public static GetOrCreateAgwBindTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        GetOrCreateAgwBindTokenRequest self = new GetOrCreateAgwBindTokenRequest();
        return TeaModel.build(map, self);
    }

    public GetOrCreateAgwBindTokenRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

    public GetOrCreateAgwBindTokenRequest setTerminalGroupId(String terminalGroupId) {
        this.terminalGroupId = terminalGroupId;
        return this;
    }
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

}
