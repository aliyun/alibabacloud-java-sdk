// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyBackupPolicyShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the anti-ransomware policy to be modified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>11</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The name of the anti-ransomware policy to be modified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>policy_name_A</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The content of the policy to be modified. The value is a JSON string that contains the following fields:</p>
     * <ul>
     * <li><p><strong>Source</strong>: the server directories to be protected. To protect all directories, set this field to [].</p>
     * </li>
     * <li><p><strong>Include</strong>: the file types to be protected. Examples: &quot;*.jpg&quot; and &quot;*.doc&quot;.</p>
     * </li>
     * <li><p><strong>Exclude</strong>: the custom directories to be excluded. To exclude the &quot;/home/user&quot; directory, call the DescribeExcludeSystemPath operation to obtain all directories and then add the directory to be excluded. Example: exclude the &quot;/home/user&quot; directory.</p>
     * </li>
     * <li><p><strong>Schedule</strong>: the execution start time and execution interval of the data backup task. Specify a time during off-peak hours, preferably not on the hour.</p>
     * <ul>
     * <li><p>Example 1: I|1583216092|P21D indicates that the execution start time is 2020-03-03 14:14:52 and the execution interval is 3 weeks.</p>
     * </li>
     * <li><p>Example 2: I|1583216092|PT24H indicates that the execution start time is 2020-03-03 14:14:52 and the execution interval is 24 hours.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p><strong>Retention</strong>: the retention period of backup data, in days. 7 indicates 1 week, 365 indicates 1 year, and -1 indicates permanent retention.</p>
     * </li>
     * <li><p><strong>SpeedLimiter</strong>: the backup network bandwidth limit. Example: 12:15:15360|6:12:5120 indicates a limit of 15 MB from 12:00 to 15:00 and 5 MB from 06:00 to 12:00.
     * For cloud servers connected to the internal network, do not limit the backup network bandwidth. To remove the network bandwidth limit, set this parameter to an empty string (&quot;&quot;).</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Source&quot;:[&quot;home&quot;,&quot;admin&quot;]}</p>
     */
    @NameInMap("Policy")
    public String policyShrink;

    /**
     * <p>The region where the server to which the policy applies resides.</p>
     * <p>You can call the <a href="~~DescribeSupportRegion~~">DescribeSupportRegion</a> operation to query the regions supported by the anti-ransomware feature.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("PolicyRegionId")
    public String policyRegionId;

    /**
     * <p>The version of the policy. You can call the <a href="~~DescribeBackupPolicies~~">DescribeBackupPolicies</a> operation to query the version.</p>
     * <ul>
     * <li><strong>1.0.0</strong></li>
     * <li><strong>2.0.0</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2.0.0</p>
     */
    @NameInMap("PolicyVersion")
    public String policyVersion;

    /**
     * <p>The ID of the member account (Alibaba Cloud account) in the resource directory.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The method to cover assets. Valid values:</p>
     * <ul>
     * <li><strong>ALL_MACHINE</strong>: all assets<blockquote>
     * <p>If you want to cover all assets of this type, set this parameter to <strong>ALL_MACHINE</strong>. In this case, <strong>UuidList</strong> is invalid. Only one policy that covers all assets can exist for the same server type.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ALL_MACHINE</p>
     */
    @NameInMap("SelectType")
    public String selectType;

    /**
     * <p>The server type. Valid values:</p>
     * <ul>
     * <li><strong>ALIYUN</strong>: Alibaba Cloud server</li>
     * <li><strong>OUT_CLOUD</strong>: non-Alibaba Cloud server</li>
     * <li><strong>TRIPARTITE</strong>: simple application server</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ALIYUN</p>
     */
    @NameInMap("ServerType")
    public String serverType;

    /**
     * <p>The UUIDs of the servers protected by the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;3bb30859-b3b5-4f28-868f-b0892c98****&quot;, &quot;3bb30859-b3b5-4f28-868f-b0892c98****&quot;]</p>
     */
    @NameInMap("UuidList")
    public java.util.List<String> uuidList;

    public static ModifyBackupPolicyShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyBackupPolicyShrinkRequest self = new ModifyBackupPolicyShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ModifyBackupPolicyShrinkRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public ModifyBackupPolicyShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyBackupPolicyShrinkRequest setPolicyShrink(String policyShrink) {
        this.policyShrink = policyShrink;
        return this;
    }
    public String getPolicyShrink() {
        return this.policyShrink;
    }

    public ModifyBackupPolicyShrinkRequest setPolicyRegionId(String policyRegionId) {
        this.policyRegionId = policyRegionId;
        return this;
    }
    public String getPolicyRegionId() {
        return this.policyRegionId;
    }

    public ModifyBackupPolicyShrinkRequest setPolicyVersion(String policyVersion) {
        this.policyVersion = policyVersion;
        return this;
    }
    public String getPolicyVersion() {
        return this.policyVersion;
    }

    public ModifyBackupPolicyShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyBackupPolicyShrinkRequest setSelectType(String selectType) {
        this.selectType = selectType;
        return this;
    }
    public String getSelectType() {
        return this.selectType;
    }

    public ModifyBackupPolicyShrinkRequest setServerType(String serverType) {
        this.serverType = serverType;
        return this;
    }
    public String getServerType() {
        return this.serverType;
    }

    public ModifyBackupPolicyShrinkRequest setUuidList(java.util.List<String> uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

}
