// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddUninstallClientsByUuidsRequest extends TeaModel {
    /**
     * <p>The method name. Default value: init.</p>
     * 
     * <strong>example:</strong>
     * <p>init</p>
     */
    @NameInMap("CallMethod")
    public String callMethod;

    /**
     * <p>The feedback information.</p>
     * 
     * <strong>example:</strong>
     * <p>reinstall</p>
     */
    @NameInMap("Feedback")
    public String feedback;

    /**
     * <p>The region where the server is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The UUIDs of the non-Alibaba Cloud servers to unbind. Separate multiple UUIDs with commas (,).</p>
     * <blockquote>
     * <p>Call the <a href="https://help.aliyun.com/document_detail/141932.html">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>inet-183707ae-3bdf-4db0-b771-3e9962bf****,inet-49dceccc-4f01-469b-8411-2416ea12****</p>
     */
    @NameInMap("Uuids")
    public String uuids;

    public static AddUninstallClientsByUuidsRequest build(java.util.Map<String, ?> map) throws Exception {
        AddUninstallClientsByUuidsRequest self = new AddUninstallClientsByUuidsRequest();
        return TeaModel.build(map, self);
    }

    public AddUninstallClientsByUuidsRequest setCallMethod(String callMethod) {
        this.callMethod = callMethod;
        return this;
    }
    public String getCallMethod() {
        return this.callMethod;
    }

    public AddUninstallClientsByUuidsRequest setFeedback(String feedback) {
        this.feedback = feedback;
        return this;
    }
    public String getFeedback() {
        return this.feedback;
    }

    public AddUninstallClientsByUuidsRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public AddUninstallClientsByUuidsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public AddUninstallClientsByUuidsRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public AddUninstallClientsByUuidsRequest setUuids(String uuids) {
        this.uuids = uuids;
        return this;
    }
    public String getUuids() {
        return this.uuids;
    }

}
