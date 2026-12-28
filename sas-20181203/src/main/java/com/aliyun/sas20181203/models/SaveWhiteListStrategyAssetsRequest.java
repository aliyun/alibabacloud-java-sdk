// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SaveWhiteListStrategyAssetsRequest extends TeaModel {
    /**
     * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The operations. This parameter is in JSON format. Pay attention to the case sensitivity when you specify this parameter. This parameter includes the following fields:</p>
     * <ul>
     * <li><strong>status</strong>: the operation. Valid values:<ul>
     * <li><strong>0</strong>: delete</li>
     * <li><strong>1</strong>: add</li>
     * </ul>
     * </li>
     * <li><strong>target</strong>: the UUID of the asset. For more information about the valid values of this field, see the description.</li>
     * </ul>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain the value of the <strong>target</strong> field.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;status&quot;:0,&quot;target&quot;:&quot;c98dcd24-fa57-4759-b5ec-f8a4ffeed****&quot;}]</p>
     */
    @NameInMap("Operations")
    public String operations;

    /**
     * <p>The type of the policy. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: learning policy</li>
     * <li><strong>2</strong>: application policy</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RelationType")
    public Integer relationType;

    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
     * 
     * <strong>example:</strong>
     * <p>115.193.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The ID of the policy.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeWhiteListStrategyList~~">DescribeWhiteListStrategyList</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2730</p>
     */
    @NameInMap("StrategyId")
    public Long strategyId;

    public static SaveWhiteListStrategyAssetsRequest build(java.util.Map<String, ?> map) throws Exception {
        SaveWhiteListStrategyAssetsRequest self = new SaveWhiteListStrategyAssetsRequest();
        return TeaModel.build(map, self);
    }

    public SaveWhiteListStrategyAssetsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SaveWhiteListStrategyAssetsRequest setOperations(String operations) {
        this.operations = operations;
        return this;
    }
    public String getOperations() {
        return this.operations;
    }

    public SaveWhiteListStrategyAssetsRequest setRelationType(Integer relationType) {
        this.relationType = relationType;
        return this;
    }
    public Integer getRelationType() {
        return this.relationType;
    }

    public SaveWhiteListStrategyAssetsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public SaveWhiteListStrategyAssetsRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public SaveWhiteListStrategyAssetsRequest setStrategyId(Long strategyId) {
        this.strategyId = strategyId;
        return this;
    }
    public Long getStrategyId() {
        return this.strategyId;
    }

}
