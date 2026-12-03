// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteTerminalGroupRequest extends TeaModel {
    /**
     * <p>The business type of the terminal.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    /**
     * <p>The ID of the terminal group to delete.</p>
     * 
     * <strong>example:</strong>
     * <p>tg-example</p>
     */
    @NameInMap("TerminalGroupId")
    public String terminalGroupId;

    public static DeleteTerminalGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteTerminalGroupRequest self = new DeleteTerminalGroupRequest();
        return TeaModel.build(map, self);
    }

    public DeleteTerminalGroupRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

    public DeleteTerminalGroupRequest setTerminalGroupId(String terminalGroupId) {
        this.terminalGroupId = terminalGroupId;
        return this;
    }
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

}
