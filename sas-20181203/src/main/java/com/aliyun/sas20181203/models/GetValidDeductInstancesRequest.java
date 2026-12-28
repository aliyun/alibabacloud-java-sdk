// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetValidDeductInstancesRequest extends TeaModel {
    /**
     * <p>Instance ID of the resource plan instance. You can call the <a href="https://www.alibabacloud.com/help/en/user-center/developer-reference/api-bssopenapi-2017-12-14-queryresourcepackageinstances">QueryResourcePackageInstances</a> operation to query instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>sas_cspm_dp_cn-***80001</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The code of the resource plan name. Valid values:</p>
     * <ul>
     * <li><strong>sas_vul_dp_cn</strong>: vulnerability resource plan</li>
     * <li><strong>sas_cspm_dp_cn</strong>: CSPM resource plan</li>
     * <li><strong>sas_viruspackage_dp_cn</strong>: Anti-virus Edition resource plan</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>sas_vul_dp_cn</p>
     */
    @NameInMap("Modules")
    public String modules;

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
     * <p>The status of the resource plan. Default value: valid. This parameter cannot be modified.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static GetValidDeductInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        GetValidDeductInstancesRequest self = new GetValidDeductInstancesRequest();
        return TeaModel.build(map, self);
    }

    public GetValidDeductInstancesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetValidDeductInstancesRequest setModules(String modules) {
        this.modules = modules;
        return this;
    }
    public String getModules() {
        return this.modules;
    }

    public GetValidDeductInstancesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetValidDeductInstancesRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
