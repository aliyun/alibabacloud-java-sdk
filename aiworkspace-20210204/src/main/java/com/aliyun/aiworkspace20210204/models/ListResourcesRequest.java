// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiworkspace20210204.models;

import com.aliyun.tea.*;

public class ListResourcesRequest extends TeaModel {
    /**
     * <p>The name of the resource group. For more information about how to obtain the name of a resource group, see <a href="https://help.aliyun.com/document_detail/449143.html">ListResources</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>group</p>
     */
    @NameInMap("GroupName")
    public String groupName;

    /**
     * <p>The collection of label filter conditions, separated by commas. Only resources that meet all these label conditions are returned.</p>
     * <p>Currently, only resources whose ProductType is set to ACS support filtering by this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>system.supported.dsw=true,system.supported.dlc=true</p>
     */
    @NameInMap("Labels")
    public String labels;

    /**
     * <p>The option. Valid values:</p>
     * <ul>
     * <li>ListResourceByWorkspace (default): Retrieves the list of resources in a workspace.</li>
     * <li>ListResource: Retrieves the list of resources of a user.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ListResourceByWorkspace</p>
     */
    @NameInMap("Option")
    public String option;

    /**
     * <p>The page number of the resources. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries to return on each page in a paged query. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p><strong>[Deprecated]</strong> This field is deprecated and will be removed. Use the ResourceType field instead.</p>
     * 
     * <strong>example:</strong>
     * <p>MaxCompute</p>
     */
    @NameInMap("ProductTypes")
    public String productTypes;

    /**
     * <p>The collection of quota IDs, separated by commas. Only resources that have all these quota IDs are returned.</p>
     * <blockquote>
     * <p>Currently, only resources whose ResourceTypes is set to ACS support filtering by this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>quota-k<strong><strong><strong>da,quota-cd</strong></strong></strong>w</p>
     */
    @NameInMap("QuotaIds")
    public String quotaIds;

    /**
     * <p>The name of the resource. The name must meet the following requirements:</p>
     * <ul>
     * <li>The name must be 3 to 28 characters in length.</li>
     * <li>The name must be unique within the same region.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>resource</p>
     */
    @NameInMap("ResourceName")
    public String resourceName;

    /**
     * <p>The list of resource types. Valid values:</p>
     * <ul>
     * <li><p>MaxCompute: MaxCompute resources</p>
     * </li>
     * <li><p>ECS: general computing resources</p>
     * </li>
     * <li><p>Lingjun: Lingjun AI computing resources</p>
     * </li>
     * <li><p>ACS: ACS compute resources</p>
     * </li>
     * <li><p>FLINK: Flink resources</p>
     * </li>
     * <li><p>SelfManagedAckPro: ACK Pro unified management cluster resources</p>
     * </li>
     * <li><p>SelfManagedAckLingjun: ACK Lingjun unified management cluster resources</p>
     * </li>
     * <li><p>SelfManagedASI: ASI unified management cluster resources (third-party cloud)</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>MaxCompute</p>
     */
    @NameInMap("ResourceTypes")
    public String resourceTypes;

    /**
     * <p>Specifies whether to display detailed information. Currently, the detailed information includes the Quotas field. Valid values:</p>
     * <ul>
     * <li>true (default): Displays detailed information.</li>
     * <li>false: Does not display detailed information.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Verbose")
    public Boolean verbose;

    /**
     * <p>The collection of fields to return, separated by commas. Valid values:</p>
     * <ul>
     * <li>Quota</li>
     * <li>Label</li>
     * <li>IsDefault</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Quota,IsDefault</p>
     */
    @NameInMap("VerboseFields")
    public String verboseFields;

    /**
     * <p>The workspace ID. For more information about how to obtain a workspace ID, see <a href="https://help.aliyun.com/document_detail/449124.html">ListWorkspaces</a>.</p>
     * <ul>
     * <li>If the Option parameter is set to ListResourceByWorkspace, this parameter is required.</li>
     * <li>If the Option parameter is set to ListResource, you do not need to specify this parameter.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListResourcesRequest self = new ListResourcesRequest();
        return TeaModel.build(map, self);
    }

    public ListResourcesRequest setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public ListResourcesRequest setLabels(String labels) {
        this.labels = labels;
        return this;
    }
    public String getLabels() {
        return this.labels;
    }

    public ListResourcesRequest setOption(String option) {
        this.option = option;
        return this;
    }
    public String getOption() {
        return this.option;
    }

    public ListResourcesRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListResourcesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListResourcesRequest setProductTypes(String productTypes) {
        this.productTypes = productTypes;
        return this;
    }
    public String getProductTypes() {
        return this.productTypes;
    }

    public ListResourcesRequest setQuotaIds(String quotaIds) {
        this.quotaIds = quotaIds;
        return this;
    }
    public String getQuotaIds() {
        return this.quotaIds;
    }

    public ListResourcesRequest setResourceName(String resourceName) {
        this.resourceName = resourceName;
        return this;
    }
    public String getResourceName() {
        return this.resourceName;
    }

    public ListResourcesRequest setResourceTypes(String resourceTypes) {
        this.resourceTypes = resourceTypes;
        return this;
    }
    public String getResourceTypes() {
        return this.resourceTypes;
    }

    public ListResourcesRequest setVerbose(Boolean verbose) {
        this.verbose = verbose;
        return this;
    }
    public Boolean getVerbose() {
        return this.verbose;
    }

    public ListResourcesRequest setVerboseFields(String verboseFields) {
        this.verboseFields = verboseFields;
        return this;
    }
    public String getVerboseFields() {
        return this.verboseFields;
    }

    public ListResourcesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
