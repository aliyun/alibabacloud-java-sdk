// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListManagedCollectorsRequest extends TeaModel {
    /**
     * <p>The maximum number of instances to return on the current page. Default value: 20. A value of 0 specifies the default value. A value greater than 100 is processed as 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>Filters instances by name. If this parameter is omitted, instances are not filtered by name.</p>
     * 
     * <strong>example:</strong>
     * <p>production-otel-collector</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The pagination token. Do not specify this parameter in the first request. For subsequent requests, use the pagination token returned from the previous response, and keep the account, region, workspace, and filter conditions unchanged. An empty response indicates that no more pages exist. The example only demonstrates the encoding format. Do not construct the token in actual requests.</p>
     * 
     * <strong>example:</strong>
     * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDptYy0wMTIzNDU2Nzg5YWJjZGVmMDEyMzQ1Njc4OWFiY2RlZg</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The instance status. Valid values: Creating, Running, Updating, Failed, Deleting, and Deleted. The status returned after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The ID of the virtual private cloud (VPC). The VPC must be the same as that of the vSwitch and security group, and the region must match the instance region.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-uf6abcdefghijklmnopqr</p>
     */
    @NameInMap("vpcId")
    public String vpcId;

    public static ListManagedCollectorsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListManagedCollectorsRequest self = new ListManagedCollectorsRequest();
        return TeaModel.build(map, self);
    }

    public ListManagedCollectorsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListManagedCollectorsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListManagedCollectorsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListManagedCollectorsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListManagedCollectorsRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
