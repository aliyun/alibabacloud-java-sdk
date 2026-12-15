// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class IndexKey extends TeaModel {
    /**
     * <p>The alias.</p>
     * 
     * <strong>example:</strong>
     * <p>myAlias</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>Specifies whether the field is case-sensitive.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("caseSensitive")
    public Boolean caseSensitive;

    /**
     * <p>Specifies whether the field contains Chinese characters.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("chn")
    public Boolean chn;

    /**
     * <p>Specifies whether statistics collection is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("doc_value")
    public Boolean docValue;

    /**
     * <p>The name of the embedding model used.</p>
     * 
     * <strong>example:</strong>
     * <p>sls-multilang-v3</p>
     */
    @NameInMap("embedding")
    public String embedding;

    /**
     * <p>Specifies whether auto index is enabled for all text fields in the JSON object.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("index_all")
    public Boolean indexAll;

    /**
     * <p>json key</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;sub_field1&quot;: {
     *         &quot;alias&quot;: &quot;&quot;,
     *         &quot;caseSensitive&quot;: false,
     *         &quot;chn&quot;: false,
     *         &quot;doc_value&quot;: true,
     *         &quot;token&quot;: [&quot;,&quot;, &quot; &quot;, &quot;&quot;&quot;, &quot;&quot;&quot;],
     *         &quot;type&quot;: &quot;text&quot;
     *     },
     *     &quot;sub_field2&quot;: {
     *         &quot;alias&quot;: &quot;&quot;,
     *         &quot;doc_value&quot;: true,
     *         &quot;type&quot;: &quot;long&quot;
     *     }
     * }</p>
     */
    @NameInMap("json_keys")
    public java.util.Map<String, IndexJsonKey> jsonKeys;

    /**
     * <p>The maximum depth.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("max_depth")
    public Long maxDepth;

    /**
     * <p>The delimiter.</p>
     */
    @NameInMap("token")
    public java.util.List<String> token;

    /**
     * <p>The field type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>text</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The vector index configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>high_recall</p>
     */
    @NameInMap("vector_index")
    public String vectorIndex;

    public static IndexKey build(java.util.Map<String, ?> map) throws Exception {
        IndexKey self = new IndexKey();
        return TeaModel.build(map, self);
    }

    public IndexKey setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public IndexKey setCaseSensitive(Boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
        return this;
    }
    public Boolean getCaseSensitive() {
        return this.caseSensitive;
    }

    public IndexKey setChn(Boolean chn) {
        this.chn = chn;
        return this;
    }
    public Boolean getChn() {
        return this.chn;
    }

    public IndexKey setDocValue(Boolean docValue) {
        this.docValue = docValue;
        return this;
    }
    public Boolean getDocValue() {
        return this.docValue;
    }

    public IndexKey setEmbedding(String embedding) {
        this.embedding = embedding;
        return this;
    }
    public String getEmbedding() {
        return this.embedding;
    }

    public IndexKey setIndexAll(Boolean indexAll) {
        this.indexAll = indexAll;
        return this;
    }
    public Boolean getIndexAll() {
        return this.indexAll;
    }

    public IndexKey setJsonKeys(java.util.Map<String, IndexJsonKey> jsonKeys) {
        this.jsonKeys = jsonKeys;
        return this;
    }
    public java.util.Map<String, IndexJsonKey> getJsonKeys() {
        return this.jsonKeys;
    }

    public IndexKey setMaxDepth(Long maxDepth) {
        this.maxDepth = maxDepth;
        return this;
    }
    public Long getMaxDepth() {
        return this.maxDepth;
    }

    public IndexKey setToken(java.util.List<String> token) {
        this.token = token;
        return this;
    }
    public java.util.List<String> getToken() {
        return this.token;
    }

    public IndexKey setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public IndexKey setVectorIndex(String vectorIndex) {
        this.vectorIndex = vectorIndex;
        return this;
    }
    public String getVectorIndex() {
        return this.vectorIndex;
    }

}
