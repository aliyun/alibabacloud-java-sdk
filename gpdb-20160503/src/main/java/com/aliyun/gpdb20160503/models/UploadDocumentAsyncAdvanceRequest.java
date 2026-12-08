// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class UploadDocumentAsyncAdvanceRequest extends TeaModel {
    /**
     * <p>The size of overlapping data between consecutive chunks. The maximum value of this parameter cannot be greater than the value of the ChunkSize parameter.</p>
     * <blockquote>
     * <p>This parameter is used to prevent context loss caused by data truncation. For example, when you upload long text, you can retain specific overlapping text content between consecutive chunks to better understand the context.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("ChunkOverlap")
    public Integer chunkOverlap;

    /**
     * <p>The strategy for processing large amounts of data: the size of each chunk when data is split into smaller parts. Maximum value: 2048.</p>
     * 
     * <strong>example:</strong>
     * <p>250</p>
     */
    @NameInMap("ChunkSize")
    public Integer chunkSize;

    /**
     * <p>The name of the document collection.</p>
     * <blockquote>
     * <p>Created by the <a href="https://help.aliyun.com/document_detail/2618448.html">CreateDocumentCollection</a> operation. You can call the <a href="https://help.aliyun.com/document_detail/2618452.html">ListDocumentCollections</a> operation to view the created document collections.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>document</p>
     */
    @NameInMap("Collection")
    public String collection;

    /**
     * <p>The ID of the instance for which vector engine optimization and acceleration is enabled. You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to view the details of all AnalyticDB for PostgreSQL instances in the target region, including the instance IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-bp12ga6v69h86****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The name of the document loader. If you do not specify this parameter, the system automatically selects the corresponding document loader in the following order based on the file name extension. Valid values:</p>
     * <ul>
     * <li>UnstructuredHTMLLoader: .html</li>
     * <li>UnstructuredMarkdownLoader: .md</li>
     * <li>PyMuPDFLoader: .pdf</li>
     * <li>PyPDFLoader: .pdf</li>
     * <li>RapidOCRPDFLoader: .pdf</li>
     * <li>PDFWithImageRefLoader: .pdf (with the text-image association feature)</li>
     * <li>JSONLoader: .json</li>
     * <li>CSVLoader: .csv</li>
     * <li>RapidOCRLoader: .png, .jpg, .jpeg, and .bmp</li>
     * <li>UnstructuredFileLoader: .eml, .msg, .rst, .txt, .docx, .epub, .odt, .pptx, and .tsv</li>
     * <li>ADBPGLoader (paid, first 3,000 pages are free): .pdf, .doc, .docx, .ppt, .pptx, .xls, .xlsx, .xlsm, .csv, .txt, .jpg, .jpeg, .png, .bmp, .gif, .md, .html, .epub, .mobi, and .rtf</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PyMuPDFLoader</p>
     */
    @NameInMap("DocumentLoaderName")
    public String documentLoaderName;

    /**
     * <p>Specifies whether to only perform document understanding and chunking without vectorization and storage. Default value: false.</p>
     * <blockquote>
     * <p>You can set this parameter to true to check the chunking effect and then optimize it as needed.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The file name of the document.</p>
     * <blockquote>
     * <ul>
     * <li>The file name must file name extension. Examples: .json, .md, and .pdf.</li>
     * <li>Supported image file extensions include .bmp, .jpg, .jpeg, .png, and .tiff.</li>
     * <li>You can use a compressed package to upload images. The file name of the compressed package must file name extension. Supported compressed package extensions include .tar, .gz, and .zip.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mydoc.txt</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The URL for public access to the document.</p>
     * <blockquote>
     * <p>We recommend that you use an SDK to call this operation. The SDK provides a method named UploadDocumentAsyncAdvance, which allows you to directly upload local files.
     * If the URL points to an image archive, the number of images in the current archive must not exceed 100.</p>
     * </blockquote>
     * <blockquote>
     * <p>Notice: 
     * The maximum size of an image uploaded by using multimodal-embedding-v1 is 3 MB.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://xx/mydoc.txt">https://xx/mydoc.txt</a></p>
     */
    @NameInMap("FileUrl")
    public java.io.InputStream fileUrlObject;

    /**
     * <p>The metadata. The value of this parameter must be the same as the Metadata parameter specified when the CreateDocumentCollection operation is called.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;mytitle&quot;,&quot;page&quot;:1}</p>
     */
    @NameInMap("Metadata")
    public java.util.Map<String, ?> metadata;

    /**
     * <p>The namespace. Default value: public. You can call the CreateNamespace operation to create a namespace and call the ListNamespaces operation to view the namespace list.</p>
     * 
     * <strong>example:</strong>
     * <p>mynamespace</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The password corresponding to the namespace. This value is specified when the CreateNamespace operation is called.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testpassword</p>
     */
    @NameInMap("NamespacePassword")
    public String namespacePassword;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The region ID of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The separators used to split large amounts of data.</p>
     * <blockquote>
     * <ul>
     * <li>This is an important parameter that determines the effect of data chunking. This parameter is related to the splitter specified by the TextSplitterName parameter.</li>
     * <li>In most cases, you do not need to specify this parameter. The server assigns separators based on the value of the TextSplitterName parameter.</li>
     * </ul>
     * </blockquote>
     */
    @NameInMap("Separators")
    public java.util.List<String> separators;

    /**
     * <p>The splitting model. This parameter can be specified when ADBPGLoader is selected for DocumentLoaderName and LLMSplitter is selected for TextSplitterName. Default value: qwen3-8b.</p>
     * <blockquote>
     * <p>Supported splitting models:
     * qwq-plus, qwq-plus-latest,
     * qwen-max, qwen-max-latest,
     * qwen-plus, qwen-plus-latest,
     * qwen-turbo, qwen-turbo-latest,
     * qwen3-235b-a22b, qwen3-32b, qwen3-30b-a3b,
     * qwen3-14b, qwen3-8b, qwen3-4b, qwen3-1.7b, qwen3-0.6b,
     * qwq-32b,
     * qwen2.5-14b-instruct-1m, qwen2.5-7b-instruct-1m,
     * qwen2.5-72b-instruct, qwen2.5-32b-instruct,
     * qwen2.5-14b-instruct, qwen2.5-7b-instruct,
     * qwen2.5-3b-instruct, qwen2.5-1.5b-instruct, qwen2.5-0.5b-instruct</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>qwen3-8b</p>
     */
    @NameInMap("SplitterModel")
    public String splitterModel;

    /**
     * <p>The name of the splitter. Valid values:</p>
     * <ul>
     * <li><strong>ChineseRecursiveTextSplitter</strong>: Inherits from RecursiveCharacterTextSplitter. By default, `[&quot;</li>
     * </ul>
     * <p>&quot;,&quot;
     * &quot;, &quot;。|!|?&quot;, &quot;.\s|!\s|?\s&quot;, &quot;;|;\s&quot;, &quot;,|,\s&quot;]` is used as the separator, and regular expressions are used to match text.</p>
     * <ul>
     * <li><strong>RecursiveCharacterTextSplitter</strong>: By default, `[&quot;</li>
     * </ul>
     * <p>&quot;, &quot;
     * &quot;, &quot; &quot;, &quot;&quot;]` is used as the separator. This splitter supports splitting code in languages such as C++, Go, Java, JS, PHP, Proto, Python, RST, Ruby, Rust, Scala, Swift, Markdown, LaTeX, HTML, Sol, and C Sharp.</p>
     * <ul>
     * <li><strong>SpacyTextSplitter</strong>: By default, `</li>
     * </ul>
     * <p>` is used as the separator, and the en_core_web_sm model of spaCy is used. This splitter can achieve better splitting effects.</p>
     * <ul>
     * <li><strong>MarkdownHeaderTextSplitter</strong>: Splits text in the format of <code>[(&quot;#&quot;, &quot;head1&quot;), (&quot;##&quot;, &quot;head2&quot;), (&quot;###&quot;, &quot;head3&quot;), (&quot;####&quot;, &quot;head4&quot;)]</code>. This splitter is suitable for Markdown text.</li>
     * <li><strong>LLMSplitter</strong>: Uses an LLM to split text. The default model is qwen3-8b. Currently, this splitter takes effect only when ADBPGLoader is selected.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ChineseRecursiveTextSplitter</p>
     */
    @NameInMap("TextSplitterName")
    public String textSplitterName;

    /**
     * <p>Specifies whether to enable VL-enhanced content recognition for complex documents. Default value: false.</p>
     * <blockquote>
     * <ul>
     * <li>For complex documents with messy layouts and formats, we recommend that you enable VL-enhanced content recognition.</li>
     * <li>After you enable VL-enhanced content recognition, document processing takes a longer time.</li>
     * <li>After you enable VL-enhanced content recognition, images in the document cannot be stored or recalled.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("VlEnhance")
    public Boolean vlEnhance;

    /**
     * <p>Specifies whether to enable title enhancement.</p>
     * <blockquote>
     * <p>You can identify the title text, mark the text in the metadata, and then combine the text with the previous-level title to achieve text enhancement.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ZhTitleEnhance")
    public Boolean zhTitleEnhance;

    public static UploadDocumentAsyncAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadDocumentAsyncAdvanceRequest self = new UploadDocumentAsyncAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public UploadDocumentAsyncAdvanceRequest setChunkOverlap(Integer chunkOverlap) {
        this.chunkOverlap = chunkOverlap;
        return this;
    }
    public Integer getChunkOverlap() {
        return this.chunkOverlap;
    }

    public UploadDocumentAsyncAdvanceRequest setChunkSize(Integer chunkSize) {
        this.chunkSize = chunkSize;
        return this;
    }
    public Integer getChunkSize() {
        return this.chunkSize;
    }

    public UploadDocumentAsyncAdvanceRequest setCollection(String collection) {
        this.collection = collection;
        return this;
    }
    public String getCollection() {
        return this.collection;
    }

    public UploadDocumentAsyncAdvanceRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public UploadDocumentAsyncAdvanceRequest setDocumentLoaderName(String documentLoaderName) {
        this.documentLoaderName = documentLoaderName;
        return this;
    }
    public String getDocumentLoaderName() {
        return this.documentLoaderName;
    }

    public UploadDocumentAsyncAdvanceRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UploadDocumentAsyncAdvanceRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public UploadDocumentAsyncAdvanceRequest setFileUrlObject(java.io.InputStream fileUrlObject) {
        this.fileUrlObject = fileUrlObject;
        return this;
    }
    public java.io.InputStream getFileUrlObject() {
        return this.fileUrlObject;
    }

    public UploadDocumentAsyncAdvanceRequest setMetadata(java.util.Map<String, ?> metadata) {
        this.metadata = metadata;
        return this;
    }
    public java.util.Map<String, ?> getMetadata() {
        return this.metadata;
    }

    public UploadDocumentAsyncAdvanceRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public UploadDocumentAsyncAdvanceRequest setNamespacePassword(String namespacePassword) {
        this.namespacePassword = namespacePassword;
        return this;
    }
    public String getNamespacePassword() {
        return this.namespacePassword;
    }

    public UploadDocumentAsyncAdvanceRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UploadDocumentAsyncAdvanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UploadDocumentAsyncAdvanceRequest setSeparators(java.util.List<String> separators) {
        this.separators = separators;
        return this;
    }
    public java.util.List<String> getSeparators() {
        return this.separators;
    }

    public UploadDocumentAsyncAdvanceRequest setSplitterModel(String splitterModel) {
        this.splitterModel = splitterModel;
        return this;
    }
    public String getSplitterModel() {
        return this.splitterModel;
    }

    public UploadDocumentAsyncAdvanceRequest setTextSplitterName(String textSplitterName) {
        this.textSplitterName = textSplitterName;
        return this;
    }
    public String getTextSplitterName() {
        return this.textSplitterName;
    }

    public UploadDocumentAsyncAdvanceRequest setVlEnhance(Boolean vlEnhance) {
        this.vlEnhance = vlEnhance;
        return this;
    }
    public Boolean getVlEnhance() {
        return this.vlEnhance;
    }

    public UploadDocumentAsyncAdvanceRequest setZhTitleEnhance(Boolean zhTitleEnhance) {
        this.zhTitleEnhance = zhTitleEnhance;
        return this;
    }
    public Boolean getZhTitleEnhance() {
        return this.zhTitleEnhance;
    }

}
