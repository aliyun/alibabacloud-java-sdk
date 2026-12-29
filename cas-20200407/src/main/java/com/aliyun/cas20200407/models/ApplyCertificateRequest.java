// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class ApplyCertificateRequest extends TeaModel {
    /**
     * <p>Specifies whether to only precheck the request. Valid values:</p>
     * <ul>
     * <li>true: sends a check request without creating an instance. The check items include whether the required parameters are specified, the request format, service limits, and ECS inventory. If the check fails, the corresponding error is returned. If the check succeeds, the DryRunOperation error code is returned.</li>
     * <li>false: sends a regular request. If the check succeeds, the instance is directly created.</li>
     * </ul>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the instance. You must first obtain an instance by subscribing to it in the Alibaba Cloud Management Console, and then invoke the UpdateInstance operation to ensure that all application information of the instance is updated and filled in before you can apply for a certificate by invoking the ApplyCertificate operation. &lt;props=&quot;intl&quot;&gt;You can subscribe to an instance in the <a href="https://common-buy-intl.alibabacloud.com/?commodityCode=cas_intl">Digital Certificate Management Service console</a>.
     * &lt;props=&quot;china&quot;&gt;You can subscribe to an instance in the <a href="https://common-buy.aliyun.com/?commodityCode=cas_dv_public_cn">Digital Certificate Management Service console</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cas_dv-cn-rp643r82d0i1</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static ApplyCertificateRequest build(java.util.Map<String, ?> map) throws Exception {
        ApplyCertificateRequest self = new ApplyCertificateRequest();
        return TeaModel.build(map, self);
    }

    public ApplyCertificateRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ApplyCertificateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

}
