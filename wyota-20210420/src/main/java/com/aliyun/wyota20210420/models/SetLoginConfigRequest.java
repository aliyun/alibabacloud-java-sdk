// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class SetLoginConfigRequest extends TeaModel {
    /**
     * <p>控制纳管软终端在登录流程中是否隐藏组织 ID 页面。取值：true（隐藏）、false（不隐藏，默认）。不传时保留分组原有配置。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("HideOrgIdPage")
    public Boolean hideOrgIdPage;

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

    public SetLoginConfigRequest setHideOrgIdPage(Boolean hideOrgIdPage) {
        this.hideOrgIdPage = hideOrgIdPage;
        return this;
    }
    public Boolean getHideOrgIdPage() {
        return this.hideOrgIdPage;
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
