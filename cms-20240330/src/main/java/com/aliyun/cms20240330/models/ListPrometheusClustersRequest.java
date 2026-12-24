// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListPrometheusClustersRequest extends TeaModel {
    /**
     * <p>The maximum number of records to return.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The query token.</p>
     * 
     * <strong>example:</strong>
     * <p>00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The name of the instance. Partial matching is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>name1</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("prometheusClusterName")
    public String prometheusClusterName;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aek2ynnt6yncany</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("tag")
    public java.util.List<ListPrometheusClustersRequestTag> tag;

    public static ListPrometheusClustersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPrometheusClustersRequest self = new ListPrometheusClustersRequest();
        return TeaModel.build(map, self);
    }

    public ListPrometheusClustersRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPrometheusClustersRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListPrometheusClustersRequest setPrometheusClusterName(String prometheusClusterName) {
        this.prometheusClusterName = prometheusClusterName;
        return this;
    }
    public String getPrometheusClusterName() {
        return this.prometheusClusterName;
    }

    public ListPrometheusClustersRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListPrometheusClustersRequest setTag(java.util.List<ListPrometheusClustersRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<ListPrometheusClustersRequestTag> getTag() {
        return this.tag;
    }

    public static class ListPrometheusClustersRequestTag extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>key1</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>value1</p>
         */
        @NameInMap("value")
        public String value;

        public static ListPrometheusClustersRequestTag build(java.util.Map<String, ?> map) throws Exception {
            ListPrometheusClustersRequestTag self = new ListPrometheusClustersRequestTag();
            return TeaModel.build(map, self);
        }

        public ListPrometheusClustersRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListPrometheusClustersRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
