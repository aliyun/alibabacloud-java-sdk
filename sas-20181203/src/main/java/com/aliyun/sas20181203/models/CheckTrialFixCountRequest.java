// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CheckTrialFixCountRequest extends TeaModel {
    /**
     * <p>The information about the vulnerability to be handled. This parameter is in JSON format and includes the following fields:</p>
     * <ul>
     * <li><strong>name</strong>: The name of the vulnerability.</li>
     * <li><strong>uuid</strong>: The UUID of the server where the vulnerability exists.</li>
     * <li><strong>tag</strong>: The tag of the vulnerability. Valid values:<ul>
     * <li><strong>oval</strong>: Linux software vulnerability</li>
     * <li><strong>system</strong>: Windows system vulnerability</li>
     * <li><strong>cms</strong>: Web-CMS vulnerability</li>
     * </ul>
     * </li>
     * </ul>
     * <blockquote>
     * <p>Pass this parameter by using Info or by using a combination of VulNames and Uuids.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;oval:com.redhat.rhsa:def:20192143&quot;,&quot;uuid&quot;:&quot;80ee3226-1f96-4da0-a3ed-55c104e2****&quot;,&quot;tag&quot;:&quot;oval&quot;}]</p>
     */
    @NameInMap("Info")
    public String info;

    /**
     * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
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
     * <p>The type of the vulnerability to be fixed. Valid values:</p>
     * <ul>
     * <li><strong>cve</strong>: Linux vulnerability</li>
     * <li><strong>sys</strong>: Windows vulnerability</li>
     * <li><strong>cms</strong>: Web-CMS vulnerability</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cve</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The list of server UUIDs.</p>
     */
    @NameInMap("Uuids")
    public java.util.List<String> uuids;

    /**
     * <p>The collection of vulnerability names.</p>
     */
    @NameInMap("VulNames")
    public java.util.List<String> vulNames;

    public static CheckTrialFixCountRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckTrialFixCountRequest self = new CheckTrialFixCountRequest();
        return TeaModel.build(map, self);
    }

    public CheckTrialFixCountRequest setInfo(String info) {
        this.info = info;
        return this;
    }
    public String getInfo() {
        return this.info;
    }

    public CheckTrialFixCountRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CheckTrialFixCountRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CheckTrialFixCountRequest setUuids(java.util.List<String> uuids) {
        this.uuids = uuids;
        return this;
    }
    public java.util.List<String> getUuids() {
        return this.uuids;
    }

    public CheckTrialFixCountRequest setVulNames(java.util.List<String> vulNames) {
        this.vulNames = vulNames;
        return this;
    }
    public java.util.List<String> getVulNames() {
        return this.vulNames;
    }

}
