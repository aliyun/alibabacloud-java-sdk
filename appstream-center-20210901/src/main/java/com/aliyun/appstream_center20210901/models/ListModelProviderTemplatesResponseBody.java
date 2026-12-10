// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ListModelProviderTemplatesResponseBody extends TeaModel {
    /**
     * <p>The list of returned data objects.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListModelProviderTemplatesResponseBodyData> data;

    /**
     * <p>The current page number of the query results.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of query results.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListModelProviderTemplatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListModelProviderTemplatesResponseBody self = new ListModelProviderTemplatesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListModelProviderTemplatesResponseBody setData(java.util.List<ListModelProviderTemplatesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListModelProviderTemplatesResponseBodyData> getData() {
        return this.data;
    }

    public ListModelProviderTemplatesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListModelProviderTemplatesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListModelProviderTemplatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListModelProviderTemplatesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListModelProviderTemplatesResponseBodyDataModelTemplates extends TeaModel {
        /**
         * <p>The model group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-123456</p>
         */
        @NameInMap("ModelTemplateId")
        public String modelTemplateId;

        /**
         * <p>The current name of the model group.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D group</p>
         */
        @NameInMap("ModelTemplateName")
        public String modelTemplateName;

        public static ListModelProviderTemplatesResponseBodyDataModelTemplates build(java.util.Map<String, ?> map) throws Exception {
            ListModelProviderTemplatesResponseBodyDataModelTemplates self = new ListModelProviderTemplatesResponseBodyDataModelTemplates();
            return TeaModel.build(map, self);
        }

        public ListModelProviderTemplatesResponseBodyDataModelTemplates setModelTemplateId(String modelTemplateId) {
            this.modelTemplateId = modelTemplateId;
            return this;
        }
        public String getModelTemplateId() {
            return this.modelTemplateId;
        }

        public ListModelProviderTemplatesResponseBodyDataModelTemplates setModelTemplateName(String modelTemplateName) {
            this.modelTemplateName = modelTemplateName;
            return this;
        }
        public String getModelTemplateName() {
            return this.modelTemplateName;
        }

    }

    public static class ListModelProviderTemplatesResponseBodyData extends TeaModel {
        /**
         * <p>The JSON object of the model provider configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;api&quot;: &quot;openai-completions&quot;,
         *     &quot;apiKey&quot;: &quot;sk-xxxx&quot;,
         *     &quot;baseUrl&quot;: &quot;<a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a>&quot;
         * }</p>
         */
        @NameInMap("Config")
        public String config;

        /**
         * <p>The description of the model provider template.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Model Studio provider</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Indicates whether the Wuying security gateway proxy is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableWuyingProxy")
        public Boolean enableWuyingProxy;

        /**
         * <p>The number of added models visible to the caller under this configuration. If the configuration is empty, 0 is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ModelCount")
        public Integer modelCount;

        /**
         * <p>The visible model groups that the provider configuration has joined. The groups are sorted by group ID in ascending order. If no groups are joined, an empty array is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;ModelTemplateId&quot;:&quot;mt-123456&quot;,&quot;ModelTemplateName&quot;:&quot;研发组&quot;}]</p>
         */
        @NameInMap("ModelTemplates")
        public java.util.List<ListModelProviderTemplatesResponseBodyDataModelTemplates> modelTemplates;

        /**
         * <p>The name of the model provider template.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Model Studio</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The name of the model provider.</p>
         * 
         * <strong>example:</strong>
         * <p>bailian</p>
         */
        @NameInMap("ProviderName")
        public String providerName;

        /**
         * <p>The model provider template ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mpt-xxxx</p>
         */
        @NameInMap("ProviderTemplateId")
        public String providerTemplateId;

        /**
         * <p>The model provider type.</p>
         * 
         * <strong>example:</strong>
         * <p>WuyingCredit</p>
         */
        @NameInMap("ProviderType")
        public String providerType;

        /**
         * <p>Indicates whether the platform supports connection tests for the provider configuration. A value of true indicates that connection tests are supported. A value of false indicates that connection tests are not supported. This field does not indicate whether the current credentials are valid.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportConnectionTest")
        public Boolean supportConnectionTest;

        /**
         * <p>The ProviderKey of the Wuying security gateway proxy.</p>
         * 
         * <strong>example:</strong>
         * <p>wuying-key-12345</p>
         */
        @NameInMap("WuyingProviderKey")
        public String wuyingProviderKey;

        public static ListModelProviderTemplatesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListModelProviderTemplatesResponseBodyData self = new ListModelProviderTemplatesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListModelProviderTemplatesResponseBodyData setConfig(String config) {
            this.config = config;
            return this;
        }
        public String getConfig() {
            return this.config;
        }

        public ListModelProviderTemplatesResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListModelProviderTemplatesResponseBodyData setEnableWuyingProxy(Boolean enableWuyingProxy) {
            this.enableWuyingProxy = enableWuyingProxy;
            return this;
        }
        public Boolean getEnableWuyingProxy() {
            return this.enableWuyingProxy;
        }

        public ListModelProviderTemplatesResponseBodyData setModelCount(Integer modelCount) {
            this.modelCount = modelCount;
            return this;
        }
        public Integer getModelCount() {
            return this.modelCount;
        }

        public ListModelProviderTemplatesResponseBodyData setModelTemplates(java.util.List<ListModelProviderTemplatesResponseBodyDataModelTemplates> modelTemplates) {
            this.modelTemplates = modelTemplates;
            return this;
        }
        public java.util.List<ListModelProviderTemplatesResponseBodyDataModelTemplates> getModelTemplates() {
            return this.modelTemplates;
        }

        public ListModelProviderTemplatesResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListModelProviderTemplatesResponseBodyData setProviderName(String providerName) {
            this.providerName = providerName;
            return this;
        }
        public String getProviderName() {
            return this.providerName;
        }

        public ListModelProviderTemplatesResponseBodyData setProviderTemplateId(String providerTemplateId) {
            this.providerTemplateId = providerTemplateId;
            return this;
        }
        public String getProviderTemplateId() {
            return this.providerTemplateId;
        }

        public ListModelProviderTemplatesResponseBodyData setProviderType(String providerType) {
            this.providerType = providerType;
            return this;
        }
        public String getProviderType() {
            return this.providerType;
        }

        public ListModelProviderTemplatesResponseBodyData setSupportConnectionTest(Boolean supportConnectionTest) {
            this.supportConnectionTest = supportConnectionTest;
            return this;
        }
        public Boolean getSupportConnectionTest() {
            return this.supportConnectionTest;
        }

        public ListModelProviderTemplatesResponseBodyData setWuyingProviderKey(String wuyingProviderKey) {
            this.wuyingProviderKey = wuyingProviderKey;
            return this;
        }
        public String getWuyingProviderKey() {
            return this.wuyingProviderKey;
        }

    }

}
