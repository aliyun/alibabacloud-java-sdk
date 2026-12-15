// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListCollectionPoliciesRequest extends TeaModel {
    /**
     * <p>The destination project for centralized delivery. If you specify this parameter, you can perform a reverse query to find how many rules are configured with centralized delivery to the specified centralProject.</p>
     * 
     * <strong>example:</strong>
     * <p>your-central-project1</p>
     */
    @NameInMap("centralProject")
    public String centralProject;

    /**
     * <p>The log type code.</p>
     * 
     * <strong>example:</strong>
     * <p>access_log</p>
     */
    @NameInMap("dataCode")
    public String dataCode;

    /**
     * <p>The instance ID. If you specify an instance ID, you can perform a reverse query to find the rules that match the instance. This parameter must be used together with productCode and dataCode.</p>
     * 
     * <strong>example:</strong>
     * <p>your-test-bucket1</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The start row of the query. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("offset")
    public Integer offset;

    /**
     * <p>The rule name.</p>
     * 
     * <strong>example:</strong>
     * <p>your_log_policy</p>
     */
    @NameInMap("policyName")
    public String policyName;

    /**
     * <p>The product code.</p>
     * 
     * <strong>example:</strong>
     * <p>oss</p>
     */
    @NameInMap("productCode")
    public String productCode;

    /**
     * <p>The number of entries per page in a paged query. Default value: 50. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("size")
    public Integer size;

    public static ListCollectionPoliciesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCollectionPoliciesRequest self = new ListCollectionPoliciesRequest();
        return TeaModel.build(map, self);
    }

    public ListCollectionPoliciesRequest setCentralProject(String centralProject) {
        this.centralProject = centralProject;
        return this;
    }
    public String getCentralProject() {
        return this.centralProject;
    }

    public ListCollectionPoliciesRequest setDataCode(String dataCode) {
        this.dataCode = dataCode;
        return this;
    }
    public String getDataCode() {
        return this.dataCode;
    }

    public ListCollectionPoliciesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListCollectionPoliciesRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public ListCollectionPoliciesRequest setPolicyName(String policyName) {
        this.policyName = policyName;
        return this;
    }
    public String getPolicyName() {
        return this.policyName;
    }

    public ListCollectionPoliciesRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public ListCollectionPoliciesRequest setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

}
