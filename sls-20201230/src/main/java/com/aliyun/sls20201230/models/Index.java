// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class Index extends TeaModel {
    /**
     * <p>The field index configuration. The key is the field name, and the value is the field index configuration. At least one of the full-text index, field index, or scan index must be specified. Field index example:</p>
     * <pre><code>{
     *     &quot;region&quot;: {
     *       &quot;doc_value&quot;: true,
     *       &quot;alias&quot;: &quot;&quot;,
     *       &quot;type&quot;: &quot;text&quot;,
     *       &quot;caseSensitive&quot;: false,
     *       &quot;chn&quot;: false,
     *       &quot;token&quot;: [&quot;,&quot;,&quot; &quot;,&quot;\&quot;&quot;,&quot;\&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
     *     },
     *     &quot;end_time&quot;: {
     *       &quot;doc_value&quot;: true,
     *       &quot;alias&quot;: &quot;&quot;,
     *       &quot;type&quot;: &quot;long&quot;
     *     },
     *     &quot;request_time&quot;: {
     *       &quot;doc_value&quot;: true,
     *       &quot;alias&quot;: &quot;&quot;,
     *       &quot;type&quot;: &quot;double&quot;
     *     }
     *   }
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;region&quot;: {
     *       &quot;doc_value&quot;: true,
     *       &quot;alias&quot;: &quot;&quot;,
     *       &quot;type&quot;: &quot;text&quot;,
     *       &quot;caseSensitive&quot;: false,
     *       &quot;chn&quot;: false,
     *       &quot;token&quot;: [&quot;,&quot;,&quot; &quot;,&quot;&quot;&quot;,&quot;&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
     *     },
     *     &quot;end_time&quot;: {
     *       &quot;doc_value&quot;: true,
     *       &quot;alias&quot;: &quot;&quot;,
     *       &quot;type&quot;: &quot;long&quot;
     *     },
     *     &quot;request_time&quot;: {
     *       &quot;doc_value&quot;: true,
     *       &quot;alias&quot;: &quot;&quot;,
     *       &quot;type&quot;: &quot;double&quot;
     *     }
     *   }</p>
     */
    @NameInMap("keys")
    public java.util.Map<String, IndexKey> keys;

    /**
     * <p>The full-text index configuration. At least one of the full-text index, field index, or scan index must be specified. Full-text index example:</p>
     * <pre><code>{
     *     &quot;chn&quot;: false,
     *     &quot;caseSensitive&quot;: false,
     *     &quot;token&quot;:[&quot;,&quot;,&quot; &quot;,&quot;\&quot;&quot;,&quot;\&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
     * }
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;chn&quot;: false,
     *     &quot;caseSensitive&quot;: false,
     *     &quot;token&quot;:[&quot;,&quot;,&quot; &quot;,&quot;&quot;&quot;,&quot;&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
     * }</p>
     */
    @NameInMap("line")
    public IndexLine line;

    /**
     * <p>Specifies whether to enable LogReduce. After this feature is enabled, at most one of the whitelist and blacklist takes effect. Valid values:</p>
     * <ul>
     * <li>true: enables LogReduce.</li>
     * <li>false: disables LogReduce. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("log_reduce")
    public Boolean logReduce;

    /**
     * <p>The blacklist for filtering LogReduce fields. This parameter takes effect only when LogReduce is enabled.</p>
     */
    @NameInMap("log_reduce_black_list")
    public java.util.List<String> logReduceBlackList;

    /**
     * <p>The whitelist for filtering LogReduce fields. This parameter takes effect only when LogReduce is enabled.</p>
     */
    @NameInMap("log_reduce_white_list")
    public java.util.List<String> logReduceWhiteList;

    /**
     * <p>By default, the maximum length of a field value in Simple Log Service is 2,048 bytes (2 KB). To modify the maximum length of a field value, you can set the maximum length of a text field for analytics. Valid values: 64 to 16384. Unit: bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>2048</p>
     */
    @NameInMap("max_text_len")
    public Integer maxTextLen;

    /**
     * <p>Specifies whether to enable the scan index. At least one of the full-text index, field index, or scan index must be specified.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("scan_index")
    public Boolean scanIndex;

    public static Index build(java.util.Map<String, ?> map) throws Exception {
        Index self = new Index();
        return TeaModel.build(map, self);
    }

    public Index setKeys(java.util.Map<String, IndexKey> keys) {
        this.keys = keys;
        return this;
    }
    public java.util.Map<String, IndexKey> getKeys() {
        return this.keys;
    }

    public Index setLine(IndexLine line) {
        this.line = line;
        return this;
    }
    public IndexLine getLine() {
        return this.line;
    }

    public Index setLogReduce(Boolean logReduce) {
        this.logReduce = logReduce;
        return this;
    }
    public Boolean getLogReduce() {
        return this.logReduce;
    }

    public Index setLogReduceBlackList(java.util.List<String> logReduceBlackList) {
        this.logReduceBlackList = logReduceBlackList;
        return this;
    }
    public java.util.List<String> getLogReduceBlackList() {
        return this.logReduceBlackList;
    }

    public Index setLogReduceWhiteList(java.util.List<String> logReduceWhiteList) {
        this.logReduceWhiteList = logReduceWhiteList;
        return this;
    }
    public java.util.List<String> getLogReduceWhiteList() {
        return this.logReduceWhiteList;
    }

    public Index setMaxTextLen(Integer maxTextLen) {
        this.maxTextLen = maxTextLen;
        return this;
    }
    public Integer getMaxTextLen() {
        return this.maxTextLen;
    }

    public Index setScanIndex(Boolean scanIndex) {
        this.scanIndex = scanIndex;
        return this;
    }
    public Boolean getScanIndex() {
        return this.scanIndex;
    }

    public static class IndexLine extends TeaModel {
        /**
         * <p>Specifies whether to enable automatic index discovery. After this feature is enabled, fields without indexes in logs are automatically discovered and added to auto_text_keys (automatically discovered indexed fields). The automatically discovered indexed fields are of the text type, have the statistical analysis feature enabled, and inherit the case sensitivity and token configurations from the full-text index.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("auto_key_detect")
        public Boolean autoKeyDetect;

        /**
         * <p>The automatically discovered indexed fields. The automatically discovered indexed fields are of the text type, have the statistical analysis feature enabled, and inherit the case sensitivity and token configurations from the full-text index. After automatic index discovery is disabled, the previously discovered indexes are retained unless this field is explicitly cleared.</p>
         */
        @NameInMap("auto_text_keys")
        public java.util.List<String> autoTextKeys;

        /**
         * <p>Specifies whether the index is case-sensitive. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("caseSensitive")
        public Boolean caseSensitive;

        /**
         * <p>Specifies whether logs contain Chinese characters. Default value: false. After this feature is enabled, the write performance may decrease.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("chn")
        public Boolean chn;

        /**
         * <p>The list of excluded fields. This parameter cannot be specified at the same time as include_keys.</p>
         */
        @NameInMap("exclude_keys")
        public java.util.List<String> excludeKeys;

        /**
         * <p>The list of included fields. This parameter cannot be specified at the same time as exclude_keys.</p>
         */
        @NameInMap("include_keys")
        public java.util.List<String> includeKeys;

        /**
         * <p>The list of tokens. You can configure a token to specify the tokenization method for the field.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("token")
        public java.util.List<String> token;

        public static IndexLine build(java.util.Map<String, ?> map) throws Exception {
            IndexLine self = new IndexLine();
            return TeaModel.build(map, self);
        }

        public IndexLine setAutoKeyDetect(Boolean autoKeyDetect) {
            this.autoKeyDetect = autoKeyDetect;
            return this;
        }
        public Boolean getAutoKeyDetect() {
            return this.autoKeyDetect;
        }

        public IndexLine setAutoTextKeys(java.util.List<String> autoTextKeys) {
            this.autoTextKeys = autoTextKeys;
            return this;
        }
        public java.util.List<String> getAutoTextKeys() {
            return this.autoTextKeys;
        }

        public IndexLine setCaseSensitive(Boolean caseSensitive) {
            this.caseSensitive = caseSensitive;
            return this;
        }
        public Boolean getCaseSensitive() {
            return this.caseSensitive;
        }

        public IndexLine setChn(Boolean chn) {
            this.chn = chn;
            return this;
        }
        public Boolean getChn() {
            return this.chn;
        }

        public IndexLine setExcludeKeys(java.util.List<String> excludeKeys) {
            this.excludeKeys = excludeKeys;
            return this;
        }
        public java.util.List<String> getExcludeKeys() {
            return this.excludeKeys;
        }

        public IndexLine setIncludeKeys(java.util.List<String> includeKeys) {
            this.includeKeys = includeKeys;
            return this;
        }
        public java.util.List<String> getIncludeKeys() {
            return this.includeKeys;
        }

        public IndexLine setToken(java.util.List<String> token) {
            this.token = token;
            return this;
        }
        public java.util.List<String> getToken() {
            return this.token;
        }

    }

}
