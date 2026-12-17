// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class DescribeARMServerInstancesRequest extends TeaModel {
    /**
     * <p>The list of container specifications.</p>
     */
    @NameInMap("AICSpecs")
    public java.util.List<String> AICSpecs;

    /**
     * <p>Specifies whether the query results include container information. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The query results include container information.</p>
     * </li>
     * <li><p><strong>false</strong>: The query results do not include container information.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DescribeAICInstances")
    public Boolean describeAICInstances;

    /**
     * <p>The list of ENS edge zone IDs.</p>
     */
    @NameInMap("EnsRegionIds")
    public java.util.List<String> ensRegionIds;

    /**
     * <p>The end time of the query. Format: yyyy-MM-dd. By default, no time limit is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>2006-01-03</p>
     */
    @NameInMap("MaxDate")
    public String maxDate;

    /**
     * <p>The start time of the query. Format: yyyy-MM-dd. By default, no time limit is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>2006-01-02</p>
     */
    @NameInMap("MinDate")
    public String minDate;

    /**
     * <p>The server name.</p>
     * 
     * <strong>example:</strong>
     * <p>Server-Name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The sorting method for query results. You can sort the results by one or more of the following fields: ServerIdSort (server ID), ServerNameSort (server name), ExpireTimeSort (expiration time), CreationTimeSort (creation time), and EnsRegionIdSort (edge zone ID).</p>
     * <p>Valid values for the sort order: asc for ascending order, and desc for descending order.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ServerIdSort&quot;:&quot;desc&quot;,&quot;ServerNameSort&quot;:&quot;desc&quot;,&quot;ExpireTimeSort&quot;:&quot;asc&quot;}</p>
     */
    @NameInMap("OrderByParams")
    public String orderByParams;

    /**
     * <p>The page number of the list to query. The minimum value is <strong>1</strong>.</p>
     * <p>Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The paging Settings for the number of entries per page in a paged query. Maximum value: <strong>100</strong>.</p>
     * <p>Default value: <strong>10</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The list of server instance IDs.</p>
     */
    @NameInMap("ServerIds")
    public java.util.List<String> serverIds;

    /**
     * <p>The list of server specifications.</p>
     */
    @NameInMap("ServerSpecs")
    public java.util.List<String> serverSpecs;

    /**
     * <p>The list of operation states.</p>
     */
    @NameInMap("States")
    public java.util.List<String> states;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tags")
    public java.util.List<DescribeARMServerInstancesRequestTags> tags;

    public static DescribeARMServerInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeARMServerInstancesRequest self = new DescribeARMServerInstancesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeARMServerInstancesRequest setAICSpecs(java.util.List<String> AICSpecs) {
        this.AICSpecs = AICSpecs;
        return this;
    }
    public java.util.List<String> getAICSpecs() {
        return this.AICSpecs;
    }

    public DescribeARMServerInstancesRequest setDescribeAICInstances(Boolean describeAICInstances) {
        this.describeAICInstances = describeAICInstances;
        return this;
    }
    public Boolean getDescribeAICInstances() {
        return this.describeAICInstances;
    }

    public DescribeARMServerInstancesRequest setEnsRegionIds(java.util.List<String> ensRegionIds) {
        this.ensRegionIds = ensRegionIds;
        return this;
    }
    public java.util.List<String> getEnsRegionIds() {
        return this.ensRegionIds;
    }

    public DescribeARMServerInstancesRequest setMaxDate(String maxDate) {
        this.maxDate = maxDate;
        return this;
    }
    public String getMaxDate() {
        return this.maxDate;
    }

    public DescribeARMServerInstancesRequest setMinDate(String minDate) {
        this.minDate = minDate;
        return this;
    }
    public String getMinDate() {
        return this.minDate;
    }

    public DescribeARMServerInstancesRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeARMServerInstancesRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public DescribeARMServerInstancesRequest setOrderByParams(String orderByParams) {
        this.orderByParams = orderByParams;
        return this;
    }
    public String getOrderByParams() {
        return this.orderByParams;
    }

    public DescribeARMServerInstancesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeARMServerInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeARMServerInstancesRequest setServerIds(java.util.List<String> serverIds) {
        this.serverIds = serverIds;
        return this;
    }
    public java.util.List<String> getServerIds() {
        return this.serverIds;
    }

    public DescribeARMServerInstancesRequest setServerSpecs(java.util.List<String> serverSpecs) {
        this.serverSpecs = serverSpecs;
        return this;
    }
    public java.util.List<String> getServerSpecs() {
        return this.serverSpecs;
    }

    public DescribeARMServerInstancesRequest setStates(java.util.List<String> states) {
        this.states = states;
        return this;
    }
    public java.util.List<String> getStates() {
        return this.states;
    }

    public DescribeARMServerInstancesRequest setTags(java.util.List<DescribeARMServerInstancesRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<DescribeARMServerInstancesRequestTags> getTags() {
        return this.tags;
    }

    public static class DescribeARMServerInstancesRequestTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>key-1</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>value-1</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeARMServerInstancesRequestTags build(java.util.Map<String, ?> map) throws Exception {
            DescribeARMServerInstancesRequestTags self = new DescribeARMServerInstancesRequestTags();
            return TeaModel.build(map, self);
        }

        public DescribeARMServerInstancesRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeARMServerInstancesRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
