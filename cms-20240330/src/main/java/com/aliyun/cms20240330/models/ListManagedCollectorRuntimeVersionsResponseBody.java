// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListManagedCollectorRuntimeVersionsResponseBody extends TeaModel {
    /**
     * <p>The query results on the current page. To query the next page, use the nextToken value returned in the response.</p>
     */
    @NameInMap("items")
    public java.util.List<ListManagedCollectorRuntimeVersionsResponseBodyItems> items;

    /**
     * <p>The actual page size used. If this parameter is omitted or set to 0, the default value 20 is used. The maximum value is 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. An empty value indicates that no more pages are available.</p>
     * 
     * <strong>example:</strong>
     * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDowLjE2NS4w</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request. You can use this ID to locate the request on the server and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListManagedCollectorRuntimeVersionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListManagedCollectorRuntimeVersionsResponseBody self = new ListManagedCollectorRuntimeVersionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListManagedCollectorRuntimeVersionsResponseBody setItems(java.util.List<ListManagedCollectorRuntimeVersionsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListManagedCollectorRuntimeVersionsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListManagedCollectorRuntimeVersionsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListManagedCollectorRuntimeVersionsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListManagedCollectorRuntimeVersionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListManagedCollectorRuntimeVersionsResponseBodyItems extends TeaModel {
        /**
         * <p>The open-source version number of the Collector. The available values are returned by the ListManagedCollectorRuntimeVersions operation in the current region. When you switch versions, you must also submit a complete configYaml that matches the target version.</p>
         * 
         * <strong>example:</strong>
         * <p>0.165.0</p>
         */
        @NameInMap("collectorVersion")
        public String collectorVersion;

        /**
         * <p>The list of component names supported by the current Collector version.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;otlp&quot;]</p>
         */
        @NameInMap("components")
        public java.util.List<String> components;

        /**
         * <p>The initial native YAML example for this version. Before you create an instance, adjust the example based on the actual receiving protocol and data processing requirements, and submit it as configYaml.</p>
         * 
         * <strong>example:</strong>
         * <p>receivers:\\n  otlp:\\n    protocols:\\n      grpc: {}\\n      http: {}\\nprocessors:\\n  batch: {}\\nservice:\\n  pipelines:\\n    traces:\\n      receivers: [otlp]\\n      processors: [batch]\\n      exporters: [otlp_grpc/arms]\\n</p>
         */
        @NameInMap("exampleYaml")
        public String exampleYaml;

        /**
         * <p>Specifies whether the Collector version is recommended in the current region. A value of true indicates that the version is recommended. A value of false indicates that the version is available but not recommended.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("recommended")
        public Boolean recommended;

        public static ListManagedCollectorRuntimeVersionsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorRuntimeVersionsResponseBodyItems self = new ListManagedCollectorRuntimeVersionsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorRuntimeVersionsResponseBodyItems setCollectorVersion(String collectorVersion) {
            this.collectorVersion = collectorVersion;
            return this;
        }
        public String getCollectorVersion() {
            return this.collectorVersion;
        }

        public ListManagedCollectorRuntimeVersionsResponseBodyItems setComponents(java.util.List<String> components) {
            this.components = components;
            return this;
        }
        public java.util.List<String> getComponents() {
            return this.components;
        }

        public ListManagedCollectorRuntimeVersionsResponseBodyItems setExampleYaml(String exampleYaml) {
            this.exampleYaml = exampleYaml;
            return this;
        }
        public String getExampleYaml() {
            return this.exampleYaml;
        }

        public ListManagedCollectorRuntimeVersionsResponseBodyItems setRecommended(Boolean recommended) {
            this.recommended = recommended;
            return this;
        }
        public Boolean getRecommended() {
            return this.recommended;
        }

    }

}
