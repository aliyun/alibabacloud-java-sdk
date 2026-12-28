// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyLoginBaseConfigRequest extends TeaModel {
    /**
     * <p>The detailed configuration information of the unusual logon detection rule for servers. This parameter is in JSON format and includes the following fields:</p>
     * <ul>
     * <li><strong>totalCount</strong>: The total number of assets.</li>
     * <li><strong>uuidCount</strong>: The number of assets to which the rule applies.</li>
     * <li><strong>id</strong>: The ID of the unusual logon detection rule for servers.</li>
     * <li><strong>location</strong>: The name of the common logon location.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when the Type parameter is set to login_common_location.</p>
     * </blockquote>
     * <ul>
     * <li><strong>ip</strong>: The common logon IP address.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when the Type parameter is set to login_common_ip.</p>
     * </blockquote>
     * <ul>
     * <li><strong>endTime</strong>: The end time of the common logon time period.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when the Type parameter is set to login_common_time.</p>
     * </blockquote>
     * <ul>
     * <li><strong>startTime</strong>: The start time of the common logon time period.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when the Type parameter is set to login_common_time.</p>
     * </blockquote>
     * <ul>
     * <li><strong>account</strong>: The common logon account.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when the Type parameter is set to login_common_account.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;totalCount&quot;:174,&quot;uuidCount&quot;:4,&quot;location&quot;:&quot;Montenegro&quot;,&quot;id&quot;:0}</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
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
     * <p>The configuration information of the servers to which the unusual logon detection rule applies. This parameter is in JSON format and includes the following fields:</p>
     * <ul>
     * <li><strong>Target</strong>: The UUID of the server to be added or removed.</li>
     * <li><strong>targetType</strong>: The mode in which the asset is added. Valid values:<ul>
     * <li><strong>uuid</strong>: Add by single server.</li>
     * <li><strong>groupId</strong>: Add by server group.</li>
     * </ul>
     * </li>
     * <li><strong>flag</strong>: The specific operation on the asset. Valid values:<ul>
     * <li><strong>del</strong>: Remove the server from the rule.</li>
     * <li><strong>add</strong>: Add the server to the rule.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;target&quot;:&quot;inet-7c676676-06fa-442e-90fb-b802e5d6****&quot;,&quot;targetType&quot;:&quot;uuid&quot;,&quot;flag&quot;:&quot;add&quot;}]</p>
     */
    @NameInMap("Target")
    public String target;

    /**
     * <p>The type of unusual logon detection for servers to be modified. Valid values:</p>
     * <ul>
     * <li><strong>login_common_location</strong>: Common logon location.</li>
     * <li><strong>login_common_ip</strong>: Common logon IP address.</li>
     * <li><strong>login_common_time</strong>: Common logon time.</li>
     * <li><strong>login_common_account</strong>: Common logon account.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login_common_location</p>
     */
    @NameInMap("Type")
    public String type;

    public static ModifyLoginBaseConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyLoginBaseConfigRequest self = new ModifyLoginBaseConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyLoginBaseConfigRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public ModifyLoginBaseConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyLoginBaseConfigRequest setTarget(String target) {
        this.target = target;
        return this;
    }
    public String getTarget() {
        return this.target;
    }

    public ModifyLoginBaseConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
