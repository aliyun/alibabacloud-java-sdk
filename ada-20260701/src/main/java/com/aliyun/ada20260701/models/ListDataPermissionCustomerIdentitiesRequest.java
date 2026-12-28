// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDataPermissionCustomerIdentitiesRequest extends TeaModel {
    /**
     * <p>Specify either this parameter or IntegrationId.</p>
     * 
     * <strong>example:</strong>
     * <p>conn_01j8example001</p>
     */
    @NameInMap("ConnectorId")
    public String connectorId;

    /**
     * <p>Optional. Filters by department or custom group. A value of <strong>ungrouped</strong> indicates ungrouped.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>Specify either this parameter or ConnectorId.</p>
     * 
     * <strong>example:</strong>
     * <p>dpint_01j8example001</p>
     */
    @NameInMap("IntegrationId")
    public String integrationId;

    /**
     * <p>Optional. Performs a full text search by ADA ID, member name, DPI engine account, or business system user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>084102</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>Optional. Valid values: all (all members), mapped (bound members), and unmapped (unbound members).</p>
     * 
     * <strong>example:</strong>
     * <p>mapped</p>
     */
    @NameInMap("MappingStatus")
    public String mappingStatus;

    /**
     * <p>Minimum value: 1. Default value: 100. If the value exceeds 100, it is processed as 100. Explicitly passing 0 results in a parameter error.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>Do not pass this parameter for the first request. For subsequent requests, pass the value returned from the previous page and keep the filter conditions consistent. An empty string indicates the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>Optional. Specifies the business user table used to view the binding status.</p>
     * 
     * <strong>example:</strong>
     * <p>dpus_01j8example001</p>
     */
    @NameInMap("UserSourceId")
    public String userSourceId;

    public static ListDataPermissionCustomerIdentitiesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDataPermissionCustomerIdentitiesRequest self = new ListDataPermissionCustomerIdentitiesRequest();
        return TeaModel.build(map, self);
    }

    public ListDataPermissionCustomerIdentitiesRequest setConnectorId(String connectorId) {
        this.connectorId = connectorId;
        return this;
    }
    public String getConnectorId() {
        return this.connectorId;
    }

    public ListDataPermissionCustomerIdentitiesRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public ListDataPermissionCustomerIdentitiesRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public ListDataPermissionCustomerIdentitiesRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListDataPermissionCustomerIdentitiesRequest setMappingStatus(String mappingStatus) {
        this.mappingStatus = mappingStatus;
        return this;
    }
    public String getMappingStatus() {
        return this.mappingStatus;
    }

    public ListDataPermissionCustomerIdentitiesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDataPermissionCustomerIdentitiesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDataPermissionCustomerIdentitiesRequest setUserSourceId(String userSourceId) {
        this.userSourceId = userSourceId;
        return this;
    }
    public String getUserSourceId() {
        return this.userSourceId;
    }

}
