// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class SubmitIndexAddDocumentsJobRequest extends TeaModel {
    /**
     * <p>The list of category IDs.</p>
     */
    @NameInMap("CategoryIds")
    public java.util.List<String> categoryIds;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;
     * Specifies whether to enable custom chunking. This setting applies only to the files that you append in this request. For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>. Valid values (you cannot specify multiple values at the same time):</p>
     * <ul>
     * <li><strong>length</strong>: chunk by length. The text is strictly chunked based on the ChunkSize and OverlapSize values that you specify. If you do not specify these two parameters, the system uses the default values (ChunkSize is 500 and OverlapSize is 100). Chunking by length does not support the Separator parameter. Even if you specify it, it does not take effect.</li>
     * <li><strong>page</strong>: chunk by page. If you specify ChunkSize, it is taken into account during chunking. If you do not specify it, the default value 500 is used. Chunking by page does not support the OverlapSize and Separator parameters. Even if you specify them, they do not take effect.</li>
     * <li><strong>h1</strong> to <strong>h5</strong>: chunk by heading of the corresponding level (h1 is the first-level heading, and so on. The deepest supported level is h5, which is the fifth-level heading). If you specify ChunkSize, it is taken into account during chunking. If you do not specify it, the default value 500 is used. Chunking by heading does not support the OverlapSize and Separator parameters. Even if you specify them, they do not take effect.</li>
     * <li><strong>regex</strong>: chunk by regular expression. In this case, you must specify the Separator parameter. If you specify ChunkSize, it is taken into account during chunking. If you do not specify it, the default value 500 is used. Chunking by regular expression does not support the OverlapSize parameter. Even if you specify it, it does not take effect.</li>
     * </ul>
     * <p>The default value is empty, which indicates intelligent chunking.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <blockquote>
     * <p>This parameter is not available. Do not specify this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>length</p>
     */
    @NameInMap("ChunkMode")
    public String chunkMode;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;
     * The chunk size, which is the maximum number of characters that you want each text chunk to contain. This setting applies only to the files that you append in this request. If the text exceeds this length:</p>
     * <ul>
     * <li><strong>Intelligent chunking</strong> (you do not specify chunkMode): the text is likely to be truncated.</li>
     * <li><strong>Custom chunking</strong> (you specify chunkMode): the text is forcibly split.</li>
     * </ul>
     * <p>Valid values: 1 to 6000. If you do not specify this parameter, the default value 500 is used.</p>
     * <p>For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>.</p>
     * <blockquote>
     * <p>Note that if you specify the ChunkSize parameter and set it to a value less than 100, you must specify the OverlapSize parameter. You can also choose not to specify these two parameters, and the system uses the default values.</p>
     * </blockquote>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <blockquote>
     * <p>This parameter is not available. Do not specify this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("ChunkSize")
    public Integer chunkSize;

    /**
     * <p>The list of file IDs.</p>
     */
    @NameInMap("DocumentIds")
    public java.util.List<String> documentIds;

    /**
     * <p>Specifies whether to enable header concatenation for Excel files. After this feature is enabled, the knowledge base treats the first row of data in all XLSX and XLS files as the header and automatically concatenates it to each text chunk (data row). This prevents the large language model from mistakenly treating the header as a normal data row.</p>
     * <blockquote>
     * <p>We recommend that you enable this feature only when all imported files are in XLSX or XLS format and contain headers. Otherwise, do not enable this feature.</p>
     * </blockquote>
     * <p>Valid values:</p>
     * <ul>
     * <li>true: enabled</li>
     * <li>false: disabled</li>
     * </ul>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableHeaders")
    public Boolean enableHeaders;

    /**
     * <p>The optional extended information, which contains the uniqueId string field.</p>
     */
    @NameInMap("Extra")
    public SubmitIndexAddDocumentsJobRequestExtra extra;

    /**
     * <p>The ID of the knowledge base, which is the Data.Id value returned by the <strong>CreateIndex</strong> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>79c0alxxxx</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;
     * The chunk overlap size. This setting applies only to the files that you append in this request. It specifies the number of overlapping characters between the current text chunk and the previous text chunk. For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>. Valid values: 0 to 1024.</p>
     * <p>If you do not specify this parameter, the default value 100 is used.</p>
     * <blockquote>
     * <p>Note that the value of OverlapSize must be less than the value of ChunkSize. Otherwise, chunking exceptions occur.</p>
     * </blockquote>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <blockquote>
     * <p>This parameter is not available. Do not specify this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>16</p>
     */
    @NameInMap("OverlapSize")
    public Integer overlapSize;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;
     * The sentence separator. This parameter takes effect only when chunkMode is set to <strong>regex</strong>. Otherwise, it does not take effect even if you specify it. You can specify a regular expression (only one is supported) to split the file into small text chunks. For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>.</p>
     * <p>If you use intelligent chunking (you do not specify chunkMode), keep the default empty value.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <blockquote>
     * <p>This parameter is not available. Do not specify this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>(?&lt;=。)</p>
     */
    @NameInMap("Separator")
    public String separator;

    /**
     * <p>The type of the data source. Valid values:</p>
     * <ul>
     * <li>DATA_CENTER_CATEGORY: category. This value indicates that all documents under a specified category in &lt;props=&quot;china&quot;&gt;<a href="https://bailian.console.aliyun.com/?tab=app#/data-center">Application Data</a>&lt;props=&quot;intl&quot;&gt;<a href="https://modelstudio.console.alibabacloud.com/?tab=app#/data-center">Application Data</a> are imported. You can import documents from multiple categories.</li>
     * <li>DATA_CENTER_FILE: document. This value indicates that specified files in &lt;props=&quot;china&quot;&gt;<a href="https://bailian.console.aliyun.com/?tab=app#/data-center">Application Data</a>&lt;props=&quot;intl&quot;&gt;<a href="https://modelstudio.console.alibabacloud.com/?tab=app#/data-center">Application Data</a> are imported. You can import multiple files.</li>
     * </ul>
     * <blockquote>
     * <p>If you set this parameter to DATA_CENTER_CATEGORY, you must specify the CategoryIds parameter. If you set this parameter to DATA_CENTER_FILE, you must specify the DocumentIds parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DATA_CENTER_FILE</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    public static SubmitIndexAddDocumentsJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitIndexAddDocumentsJobRequest self = new SubmitIndexAddDocumentsJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitIndexAddDocumentsJobRequest setCategoryIds(java.util.List<String> categoryIds) {
        this.categoryIds = categoryIds;
        return this;
    }
    public java.util.List<String> getCategoryIds() {
        return this.categoryIds;
    }

    public SubmitIndexAddDocumentsJobRequest setChunkMode(String chunkMode) {
        this.chunkMode = chunkMode;
        return this;
    }
    public String getChunkMode() {
        return this.chunkMode;
    }

    public SubmitIndexAddDocumentsJobRequest setChunkSize(Integer chunkSize) {
        this.chunkSize = chunkSize;
        return this;
    }
    public Integer getChunkSize() {
        return this.chunkSize;
    }

    public SubmitIndexAddDocumentsJobRequest setDocumentIds(java.util.List<String> documentIds) {
        this.documentIds = documentIds;
        return this;
    }
    public java.util.List<String> getDocumentIds() {
        return this.documentIds;
    }

    public SubmitIndexAddDocumentsJobRequest setEnableHeaders(Boolean enableHeaders) {
        this.enableHeaders = enableHeaders;
        return this;
    }
    public Boolean getEnableHeaders() {
        return this.enableHeaders;
    }

    public SubmitIndexAddDocumentsJobRequest setExtra(SubmitIndexAddDocumentsJobRequestExtra extra) {
        this.extra = extra;
        return this;
    }
    public SubmitIndexAddDocumentsJobRequestExtra getExtra() {
        return this.extra;
    }

    public SubmitIndexAddDocumentsJobRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public SubmitIndexAddDocumentsJobRequest setOverlapSize(Integer overlapSize) {
        this.overlapSize = overlapSize;
        return this;
    }
    public Integer getOverlapSize() {
        return this.overlapSize;
    }

    public SubmitIndexAddDocumentsJobRequest setSeparator(String separator) {
        this.separator = separator;
        return this;
    }
    public String getSeparator() {
        return this.separator;
    }

    public SubmitIndexAddDocumentsJobRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public static class SubmitIndexAddDocumentsJobRequestExtra extends TeaModel {
        /**
         * <p>The custom unique identifier of the caller in the extended information.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-123</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        public static SubmitIndexAddDocumentsJobRequestExtra build(java.util.Map<String, ?> map) throws Exception {
            SubmitIndexAddDocumentsJobRequestExtra self = new SubmitIndexAddDocumentsJobRequestExtra();
            return TeaModel.build(map, self);
        }

        public SubmitIndexAddDocumentsJobRequestExtra setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

    }

}
