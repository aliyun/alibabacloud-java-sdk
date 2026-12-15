// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetIndexResponseBody extends TeaModel {
    /**
     * <p>The index type.</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("index_mode")
    public String indexMode;

    /**
     * <p>The field index configurations. The key is the field name, and the value is the index configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key1&quot;:{&quot;alias&quot;:&quot;test&quot;}}</p>
     */
    @NameInMap("keys")
    public java.util.Map<String, IndexKey> keys;

    /**
     * <p>The last time when the index was updated. The value is a UNIX timestamp representing the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1524155379</p>
     */
    @NameInMap("lastModifyTime")
    public Long lastModifyTime;

    /**
     * <p>The full-text index configurations.</p>
     */
    @NameInMap("line")
    public GetIndexResponseBodyLine line;

    /**
     * <p>Specifies whether LogReduce is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("log_reduce")
    public Boolean logReduce;

    /**
     * <p>The blacklist of fields filtered out by LogReduce. This parameter takes effect only when LogReduce is enabled.</p>
     */
    @NameInMap("log_reduce_black_list")
    public java.util.List<String> logReduceBlackList;

    /**
     * <p>The whitelist of fields filtered by LogReduce. This parameter takes effect only when LogReduce is enabled.</p>
     */
    @NameInMap("log_reduce_white_list")
    public java.util.List<String> logReduceWhiteList;

    /**
     * <p>The default maximum length of a field value in Simple Log Service is 2,048 bytes, which is 2 KB. To modify the maximum length of a field value, you can set the maximum length of a statistical field (text). Valid values: 64 to 16384. Unit: bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>2048</p>
     */
    @NameInMap("max_text_len")
    public Integer maxTextLen;

    /**
     * <p>The storage type. The value is fixed as pg.</p>
     * 
     * <strong>example:</strong>
     * <p>pg</p>
     */
    @NameInMap("storage")
    public String storage;

    /**
     * <p>The lifecycle of the index file. Valid values: 7, 30, and 90. Unit: days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("ttl")
    public Integer ttl;

    public static GetIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetIndexResponseBody self = new GetIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public GetIndexResponseBody setIndexMode(String indexMode) {
        this.indexMode = indexMode;
        return this;
    }
    public String getIndexMode() {
        return this.indexMode;
    }

    public GetIndexResponseBody setKeys(java.util.Map<String, IndexKey> keys) {
        this.keys = keys;
        return this;
    }
    public java.util.Map<String, IndexKey> getKeys() {
        return this.keys;
    }

    public GetIndexResponseBody setLastModifyTime(Long lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
        return this;
    }
    public Long getLastModifyTime() {
        return this.lastModifyTime;
    }

    public GetIndexResponseBody setLine(GetIndexResponseBodyLine line) {
        this.line = line;
        return this;
    }
    public GetIndexResponseBodyLine getLine() {
        return this.line;
    }

    public GetIndexResponseBody setLogReduce(Boolean logReduce) {
        this.logReduce = logReduce;
        return this;
    }
    public Boolean getLogReduce() {
        return this.logReduce;
    }

    public GetIndexResponseBody setLogReduceBlackList(java.util.List<String> logReduceBlackList) {
        this.logReduceBlackList = logReduceBlackList;
        return this;
    }
    public java.util.List<String> getLogReduceBlackList() {
        return this.logReduceBlackList;
    }

    public GetIndexResponseBody setLogReduceWhiteList(java.util.List<String> logReduceWhiteList) {
        this.logReduceWhiteList = logReduceWhiteList;
        return this;
    }
    public java.util.List<String> getLogReduceWhiteList() {
        return this.logReduceWhiteList;
    }

    public GetIndexResponseBody setMaxTextLen(Integer maxTextLen) {
        this.maxTextLen = maxTextLen;
        return this;
    }
    public Integer getMaxTextLen() {
        return this.maxTextLen;
    }

    public GetIndexResponseBody setStorage(String storage) {
        this.storage = storage;
        return this;
    }
    public String getStorage() {
        return this.storage;
    }

    public GetIndexResponseBody setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

    public static class GetIndexResponseBodyLine extends TeaModel {
        /**
         * <p>Specifies whether the index is case-sensitive. Valid values:</p>
         * <ul>
         * <li>true: The index is case-sensitive.</li>
         * <li>false: The index is not case-sensitive.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("caseSensitive")
        public Boolean caseSensitive;

        /**
         * <p>Specifies whether the index contains Chinese characters. Valid values:</p>
         * <ul>
         * <li>true: The index contains Chinese characters.</li>
         * <li>false: The index does not contain Chinese characters.</li>
         * </ul>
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
         * <p>The list of delimiters.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("token")
        public java.util.List<String> token;

        public static GetIndexResponseBodyLine build(java.util.Map<String, ?> map) throws Exception {
            GetIndexResponseBodyLine self = new GetIndexResponseBodyLine();
            return TeaModel.build(map, self);
        }

        public GetIndexResponseBodyLine setCaseSensitive(Boolean caseSensitive) {
            this.caseSensitive = caseSensitive;
            return this;
        }
        public Boolean getCaseSensitive() {
            return this.caseSensitive;
        }

        public GetIndexResponseBodyLine setChn(Boolean chn) {
            this.chn = chn;
            return this;
        }
        public Boolean getChn() {
            return this.chn;
        }

        public GetIndexResponseBodyLine setExcludeKeys(java.util.List<String> excludeKeys) {
            this.excludeKeys = excludeKeys;
            return this;
        }
        public java.util.List<String> getExcludeKeys() {
            return this.excludeKeys;
        }

        public GetIndexResponseBodyLine setIncludeKeys(java.util.List<String> includeKeys) {
            this.includeKeys = includeKeys;
            return this;
        }
        public java.util.List<String> getIncludeKeys() {
            return this.includeKeys;
        }

        public GetIndexResponseBodyLine setToken(java.util.List<String> token) {
            this.token = token;
            return this;
        }
        public java.util.List<String> getToken() {
            return this.token;
        }

    }

}
