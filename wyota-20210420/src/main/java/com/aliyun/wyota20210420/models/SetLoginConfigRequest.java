// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class SetLoginConfigRequest extends TeaModel {
    /**
     * <p>The main business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    /**
     * <p>The ID of the office network used to configure passwordless logon.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-363353****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    /**
     * <p>The ID of the terminal group for which to configure passwordless logon.</p>
     * 
     * <strong>example:</strong>
     * <p>tg-example</p>
     */
    @NameInMap("TerminalGroupId")
    public String terminalGroupId;

    public static SetLoginConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        SetLoginConfigRequest self = new SetLoginConfigRequest();
        return TeaModel.build(map, self);
    }

    public SetLoginConfigRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

    public SetLoginConfigRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public SetLoginConfigRequest setTerminalGroupId(String terminalGroupId) {
        this.terminalGroupId = terminalGroupId;
        return this;
    }
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

}
