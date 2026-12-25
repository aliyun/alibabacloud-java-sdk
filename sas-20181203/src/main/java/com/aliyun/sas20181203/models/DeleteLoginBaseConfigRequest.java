// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteLoginBaseConfigRequest extends TeaModel {
    /**
     * <p>Specifies the detailed content of the configuration to delete. Different configuration types correspond to different configuration information. Valid values:</p>
     * <ul>
     * <li><strong>login_common_ip</strong>: common logon IP address.<br>Example: {&quot;ip&quot;:&quot;10.23.23.23&quot;}</li>
     * <li><strong>login_common_time</strong>: common logon time.<br>Example: {&quot;startTime&quot;:&quot;06:00:00&quot;,&quot;endTime&quot;:&quot;16:00:00&quot;}</li>
     * <li><strong>login_common_account</strong>: common logon account.<br>Example: {&quot;account&quot;:&quot;test_account_001&quot;}</li>
     * <li><strong>login_common_location</strong>: common logon location.<br>Example: {&quot;location&quot;:&quot;Shanghai&quot;}</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;startTime&quot;:&quot;06:00:00&quot;,&quot;endTime&quot;:&quot;16:00:00&quot;}</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>To retrieve this parameter, invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>Specifies the UUID of the server for which you want to delete the configuration.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain the UUID of the server.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>4fe8e1cd-3c37-4851-b9de-124da32c****</p>
     */
    @NameInMap("Target")
    public String target;

    /**
     * <p>Specifies the type of the common logon configuration to delete. Valid values:</p>
     * <ul>
     * <li><strong>login_common_ip</strong>: common logon IP address</li>
     * <li><strong>login_common_time</strong>: common logon time</li>
     * <li><strong>login_common_account</strong>: common logon account</li>
     * <li><strong>login_common_location</strong>: common logon location</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login_common_time</p>
     */
    @NameInMap("Type")
    public String type;

    public static DeleteLoginBaseConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteLoginBaseConfigRequest self = new DeleteLoginBaseConfigRequest();
        return TeaModel.build(map, self);
    }

    public DeleteLoginBaseConfigRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public DeleteLoginBaseConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DeleteLoginBaseConfigRequest setTarget(String target) {
        this.target = target;
        return this;
    }
    public String getTarget() {
        return this.target;
    }

    public DeleteLoginBaseConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
