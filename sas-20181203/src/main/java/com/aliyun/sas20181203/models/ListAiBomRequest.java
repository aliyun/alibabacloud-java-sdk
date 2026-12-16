// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAiBomRequest extends TeaModel {
    /**
     * <p>The BOM asset name, which is the asset subtype identifier. Fuzzy match is supported. The translated name is also reverse-looked up as an identifier for matching based on the Lang parameter. Sample values: ecsInstance, serverless, linJun, ecsImage, ecsSnapshot, containerImage, pai, modelArts, tiOne, sageMaker, azureAiService, and azureMachineLearning. For AI services and tools, this parameter specifies the specific service or tool name.</p>
     * 
     * <strong>example:</strong>
     * <p>ecsInstance</p>
     */
    @NameInMap("BomName")
    public String bomName;

    /**
     * <p>The BOM type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: AI workload.</li>
     * <li><strong>1</strong>: AI image artifact.</li>
     * <li><strong>2</strong>: AI development and training.</li>
     * <li><strong>3</strong>: AI service.</li>
     * <li><strong>4</strong>: AI tool and component.
     * If you do not specify this parameter, all types are queried.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("BomType")
    public Long bomType;

    /**
     * <p>The page number of the current page. Default value: 1. This parameter takes effect only when the value is greater than 0.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies the language type for requests and response messages. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The maximum number of entries per page for token-based pagination. This is a reserved parameter and does not take effect in the current version. Use CurrentPage and PageSize for pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for token-based pagination. This is a reserved parameter and does not take effect in the current version. Use CurrentPage and PageSize for pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-next-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The number of entries to return on each page. Default value: 20. This parameter takes effect only when the value is greater than 0 and does not exceed 100. Otherwise, the default value 20 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether to filter by risk status. Valid values:</p>
     * <ul>
     * <li><strong>YES</strong>: Returns only records with risks.</li>
     * <li><strong>NO</strong>: Returns only records without risks.
     * If you do not specify this parameter, no filtering is applied.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>YES</p>
     */
    @NameInMap("RiskStatus")
    public String riskStatus;

    public static ListAiBomRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAiBomRequest self = new ListAiBomRequest();
        return TeaModel.build(map, self);
    }

    public ListAiBomRequest setBomName(String bomName) {
        this.bomName = bomName;
        return this;
    }
    public String getBomName() {
        return this.bomName;
    }

    public ListAiBomRequest setBomType(Long bomType) {
        this.bomType = bomType;
        return this;
    }
    public Long getBomType() {
        return this.bomType;
    }

    public ListAiBomRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListAiBomRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListAiBomRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAiBomRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAiBomRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAiBomRequest setRiskStatus(String riskStatus) {
        this.riskStatus = riskStatus;
        return this;
    }
    public String getRiskStatus() {
        return this.riskStatus;
    }

}
