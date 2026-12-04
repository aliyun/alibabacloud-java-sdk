// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.privatelink20200415.models;

import com.aliyun.tea.*;

public class ListVpcEndpointServiceUsersRequest extends TeaModel {
    /**
     * <p>The number of entries per page. Valid values: <strong>1</strong> to <strong>1000</strong>. Default value: <strong>50</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next query. Valid values:</p>
     * <ul>
     * <li>If this is the first query or no next query is required, leave this parameter empty.</li>
     * <li>If a next query is required, set this parameter to the <strong>NextToken</strong> value returned by the previous API call.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a4883</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The region ID of the endpoint service to query. You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to obtain the region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-huhehaote</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the endpoint service.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>epsrv-hp3vpx8yqxblby3i****</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    /**
     * <p>Retrieves the service whitelist by Alibaba Cloud account ARN. This parameter takes effect only when UserListType is set to UserARNs. If you do not specify this parameter, all service whitelist entries in the UserARN format are returned. Valid values:</p>
     * <ul>
     * <li><ul>
     * <li></li>
     * </ul>
     * </li>
     * <li>acs:ram:<em>:<Alibaba Cloud account UID>:</em>
     * Note: If you enter an Alibaba Cloud account UID for UserARN, the system automatically converts it to the ARN format. For example, if you enter 1234567890, the system automatically converts it to acs:ram:<em>:1234567890:</em>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>acs:ram:<em>:1234567890:</em></p>
     */
    @NameInMap("UserARN")
    public String userARN;

    /**
     * <p>Retrieves the service whitelist by Alibaba Cloud account UID. This parameter takes effect only when UserListType is set to Users. If you do not specify this parameter, all service whitelist entries in the UID format are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("UserId")
    public Long userId;

    /**
     * <p>The type of the service whitelist. We recommend that you use UserARNs. Valid values:</p>
     * <ul>
     * <li>Users: Filters by user ID and returns the Users list. This is the default value.</li>
     * <li>UserARNs: Filters by user ARN and returns the UserARNs list.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>UserARNs</p>
     */
    @NameInMap("UserListType")
    public String userListType;

    public static ListVpcEndpointServiceUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVpcEndpointServiceUsersRequest self = new ListVpcEndpointServiceUsersRequest();
        return TeaModel.build(map, self);
    }

    public ListVpcEndpointServiceUsersRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListVpcEndpointServiceUsersRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListVpcEndpointServiceUsersRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListVpcEndpointServiceUsersRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

    public ListVpcEndpointServiceUsersRequest setUserARN(String userARN) {
        this.userARN = userARN;
        return this;
    }
    public String getUserARN() {
        return this.userARN;
    }

    public ListVpcEndpointServiceUsersRequest setUserId(Long userId) {
        this.userId = userId;
        return this;
    }
    public Long getUserId() {
        return this.userId;
    }

    public ListVpcEndpointServiceUsersRequest setUserListType(String userListType) {
        this.userListType = userListType;
        return this;
    }
    public String getUserListType() {
        return this.userListType;
    }

}
