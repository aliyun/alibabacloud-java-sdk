// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRuleTemplateShrinkRequest extends TeaModel {
    /**
     * <p>The filter condition for the alert type. Performs an exact match on the alertType of the template. Examples: SLS, APM, Prometheus, CMS, and RUM.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS</p>
     */
    @NameInMap("alertType")
    public String alertType;

    /**
     * <p>The filter condition for the data source type. Performs an exact match and ignores case. A non-empty filter.datasourceType.eq in filterBody takes precedence over this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>PROMETHEUS</p>
     */
    @NameInMap("datasource")
    public String datasource;

    /**
     * <p>The combined filter conditions in the form of a JSON string. Supports filter.datasourceType.eq, as well as entityDomain.eq, entityType.in, entityType.notIn, namespace.eq, and productCategory.eq under filter.observeResourceConfig. Conditions at the same level are combined by using the AND logic. Non-empty conditions for the data source, namespace, and service category take precedence over the corresponding query parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;filter&quot;:{&quot;datasourceType&quot;:{&quot;eq&quot;:&quot;PROMETHEUS&quot;}}}</p>
     */
    @NameInMap("filterBody")
    public String filterBody;

    /**
     * <p>The source of the template. A value of 0 indicates custom templates of the current user, including synchronized ARMS templates. A value of 1 indicates system templates. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("isSystem")
    public Integer isSystem;

    /**
     * <p>The compatible label filter parameter. The value is a JSON object string consisting of label key-value pairs. Multiple key-value pairs must be matched at the same time. If the labels parameter is also specified and not empty, the labels parameter takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
     */
    @NameInMap("label")
    public String label;

    /**
     * <p>The label filter condition.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
     */
    @NameInMap("labels")
    public String labels;

    /**
     * <p>The display language for system templates. This parameter takes effect only when isSystem is set to 1. A value of zh indicates Chinese, and en indicates English. Default value: zh. Values such as en-US and en_US are also processed as English. Other values fall back to Chinese.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>This parameter is not used for pagination in the current template query. Use pageSize to specify the number of items per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The CloudMonitor product namespace of the template. Performs an exact match based on the value. If this parameter is not specified, no filtering is performed based on the namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>acs_ecs_dashboard</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>This parameter is not used for pagination in the current template query. Use pageNumber to specify the page number.</p>
     * 
     * <strong>example:</strong>
     * <p>Mit2bmtzZGpodDQzby01dTQ5OHU2aGZkanMma2J2Z2ZqZXI=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The page number for the paging query. Default value: 1. If you specify 0, the value is processed as 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of templates to return per page. Default value: 20. If you specify a value less than 1, the value is processed as 20. If you specify a value greater than 100, the value is processed as 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>The cloud service category of the template. Performs an exact match based on the value. If this parameter is not specified, no filtering is performed based on the service category.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("productCategory")
    public String productCategory;

    /**
     * <p>The exact filter condition based on the resource group to which the custom v2 template belongs. This condition is executed together with tag and business conditions before pagination. System and Runbook templates do not match resource group conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-example</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The keyword for filtering applicable scenarios of the template. Performs a partial match on the scenario content.</p>
     * 
     * <strong>example:</strong>
     * <p>Runbook</p>
     */
    @NameInMap("scenes")
    public String scenes;

    /**
     * <p>The historical compatibility parameter. This parameter is not used for filtering and does not change the response format. The returned ruleConfigs uniformly use the v2 format.</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("schemaVersion")
    public String schemaVersion;

    /**
     * <p>The filter condition for the template subtype. Performs an exact match on the subType of the template.</p>
     * 
     * <strong>example:</strong>
     * <p>acs.ecs.instance</p>
     */
    @NameInMap("subType")
    public String subType;

    /**
     * <p>The JSON array of user tags, such as [{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]. You can specify up to 20 tags. The key and value can be up to 64 characters in length. The key cannot be empty, duplicate, start with an underscore (_), or be acs:rm:rgId. All tag and resource group conditions are matched by using the exact AND logic and are executed together with existing business filters before pagination. System and Runbook templates do not match tag conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]</p>
     */
    @NameInMap("tags")
    public String tagsShrink;

    /**
     * <p>The keyword for filtering template names. Performs a partial match on the template name.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS CPU usage alert template</p>
     */
    @NameInMap("templateName")
    public String templateName;

    /**
     * <p>The UUID of the template. If this parameter is not empty, an exact query is performed based on the UUID, and other filter and pagination conditions are ignored. Only templates that you have permissions to read are returned, and a maximum of one result is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>template-2a5f9e12-9e4c-4eb4-96e5-22f64e46b213</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static ListAlertRuleTemplateShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRuleTemplateShrinkRequest self = new ListAlertRuleTemplateShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertRuleTemplateShrinkRequest setAlertType(String alertType) {
        this.alertType = alertType;
        return this;
    }
    public String getAlertType() {
        return this.alertType;
    }

    public ListAlertRuleTemplateShrinkRequest setDatasource(String datasource) {
        this.datasource = datasource;
        return this;
    }
    public String getDatasource() {
        return this.datasource;
    }

    public ListAlertRuleTemplateShrinkRequest setFilterBody(String filterBody) {
        this.filterBody = filterBody;
        return this;
    }
    public String getFilterBody() {
        return this.filterBody;
    }

    public ListAlertRuleTemplateShrinkRequest setIsSystem(Integer isSystem) {
        this.isSystem = isSystem;
        return this;
    }
    public Integer getIsSystem() {
        return this.isSystem;
    }

    public ListAlertRuleTemplateShrinkRequest setLabel(String label) {
        this.label = label;
        return this;
    }
    public String getLabel() {
        return this.label;
    }

    public ListAlertRuleTemplateShrinkRequest setLabels(String labels) {
        this.labels = labels;
        return this;
    }
    public String getLabels() {
        return this.labels;
    }

    public ListAlertRuleTemplateShrinkRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListAlertRuleTemplateShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertRuleTemplateShrinkRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public ListAlertRuleTemplateShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertRuleTemplateShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertRuleTemplateShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertRuleTemplateShrinkRequest setProductCategory(String productCategory) {
        this.productCategory = productCategory;
        return this;
    }
    public String getProductCategory() {
        return this.productCategory;
    }

    public ListAlertRuleTemplateShrinkRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListAlertRuleTemplateShrinkRequest setScenes(String scenes) {
        this.scenes = scenes;
        return this;
    }
    public String getScenes() {
        return this.scenes;
    }

    public ListAlertRuleTemplateShrinkRequest setSchemaVersion(String schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    public ListAlertRuleTemplateShrinkRequest setSubType(String subType) {
        this.subType = subType;
        return this;
    }
    public String getSubType() {
        return this.subType;
    }

    public ListAlertRuleTemplateShrinkRequest setTagsShrink(String tagsShrink) {
        this.tagsShrink = tagsShrink;
        return this;
    }
    public String getTagsShrink() {
        return this.tagsShrink;
    }

    public ListAlertRuleTemplateShrinkRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public ListAlertRuleTemplateShrinkRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
