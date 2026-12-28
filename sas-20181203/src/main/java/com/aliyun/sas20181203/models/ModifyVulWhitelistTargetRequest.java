// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyVulWhitelistTargetRequest extends TeaModel {
    /**
     * <p>The ID of the vulnerability whitelist.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeVulWhitelist~~">DescribeVulWhitelist</a> operation to obtain the ID of the vulnerability whitelist.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2533681</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The reason for adding the servers to the whitelist.</p>
     * 
     * <strong>example:</strong>
     * <p>1221</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud accounts).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>42.120.75.150</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>Specifies the scope where the whitelist takes effect. This field is in JSON format and contains the following fields:</p>
     * <ul>
     * <li><strong>type</strong>: the target type. Valid values:<ul>
     * <li><strong>GroupId</strong>: server group</li>
     * <li><strong>Uuid</strong>: server</li>
     * </ul>
     * </li>
     * <li><strong>uuids</strong>: the UUIDs of the servers.</li>
     * <li><strong>groupIds</strong>: the IDs of the server groups.<blockquote>
     * <p>If this value is empty, the whitelist applies to all servers. If <strong>type</strong> is set to <strong>GroupId</strong>, <strong>groupIds</strong> cannot be empty. If <strong>type</strong> is set to <strong>Uuid</strong>, <strong>uuids</strong> cannot be empty.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;type&quot;: &quot;GroupId&quot;,
     *       &quot;uuids&quot;: [],
     *       &quot;groupIds&quot;: [
     *             10782678
     *       ]
     * }</p>
     */
    @NameInMap("TargetInfo")
    public String targetInfo;

    public static ModifyVulWhitelistTargetRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyVulWhitelistTargetRequest self = new ModifyVulWhitelistTargetRequest();
        return TeaModel.build(map, self);
    }

    public ModifyVulWhitelistTargetRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public ModifyVulWhitelistTargetRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public ModifyVulWhitelistTargetRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyVulWhitelistTargetRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public ModifyVulWhitelistTargetRequest setTargetInfo(String targetInfo) {
        this.targetInfo = targetInfo;
        return this;
    }
    public String getTargetInfo() {
        return this.targetInfo;
    }

}
