// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.selectdb20230522.models;

import com.aliyun.tea.*;

public class DescribeAIResourceResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Data")
    public DescribeAIResourceResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>06758CAB-1204-5852-A471-29C87D5C1D0F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeAIResourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAIResourceResponseBody self = new DescribeAIResourceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAIResourceResponseBody setData(DescribeAIResourceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeAIResourceResponseBodyData getData() {
        return this.data;
    }

    public DescribeAIResourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeAIResourceResponseBodyDataItems extends TeaModel {
        /**
         * <p>Indicates whether the resource is the built-in default resource.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsDefault")
        public Boolean isDefault;

        /**
         * <p>The list of model names.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;deepseek-v4.1-flash&quot;]</p>
         */
        @NameInMap("Models")
        public java.util.List<String> models;

        /**
         * <p>The name of the AI resource.</p>
         * 
         * <strong>example:</strong>
         * <p>default_ai_resource</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The properties of the AI resource, which include multiple key-value pairs.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;ai.endpoint&quot;: &quot;<a href="http://sdb-***test.selectdbaiapp.pre.apsaradb.com:8000/v1/chat">http://sdb-***test.selectdbaiapp.pre.apsaradb.com:8000/v1/chat</a>&quot;,
         *   &quot;ai.apiKey&quot;: &quot;******&quot;,
         *   &quot;ai.maxRetries&quot;: &quot;3&quot;,
         *   &quot;type&quot;: &quot;ai&quot;,
         *   &quot;version&quot;: &quot;1&quot;,
         *   &quot;ai.retryDelaySecond&quot;: &quot;0&quot;,
         *   &quot;ai.temperature&quot;: &quot;-1&quot;,
         *   &quot;ai.maxToken&quot;: &quot;-1&quot;,
         *   &quot;ai.anthropicVersion&quot;: &quot;2023-06-01&quot;,
         *   &quot;ai.providerType&quot;: &quot;OPENAI&quot;,
         *   &quot;ai.modelName&quot;: &quot;deepseek-v4.1-flash&quot;,
         *   &quot;id&quot;: &quot;1795751636523&quot;,
         *   &quot;ai.dimensions&quot;: &quot;-1&quot;
         * }</p>
         */
        @NameInMap("Properties")
        public java.util.Map<String, ?> properties;

        public static DescribeAIResourceResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIResourceResponseBodyDataItems self = new DescribeAIResourceResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public DescribeAIResourceResponseBodyDataItems setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        public DescribeAIResourceResponseBodyDataItems setModels(java.util.List<String> models) {
            this.models = models;
            return this;
        }
        public java.util.List<String> getModels() {
            return this.models;
        }

        public DescribeAIResourceResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAIResourceResponseBodyDataItems setProperties(java.util.Map<String, ?> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.Map<String, ?> getProperties() {
            return this.properties;
        }

    }

    public static class DescribeAIResourceResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether the built-in AI resource is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableAIResource")
        public Boolean enableAIResource;

        /**
         * <p>The list of resources.</p>
         */
        @NameInMap("Items")
        public java.util.List<DescribeAIResourceResponseBodyDataItems> items;

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static DescribeAIResourceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIResourceResponseBodyData self = new DescribeAIResourceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeAIResourceResponseBodyData setEnableAIResource(Boolean enableAIResource) {
            this.enableAIResource = enableAIResource;
            return this;
        }
        public Boolean getEnableAIResource() {
            return this.enableAIResource;
        }

        public DescribeAIResourceResponseBodyData setItems(java.util.List<DescribeAIResourceResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<DescribeAIResourceResponseBodyDataItems> getItems() {
            return this.items;
        }

        public DescribeAIResourceResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
