// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class ListChunksRequest extends TeaModel {
    /**
     * <p>Fields is an array of field names used to filter non-private fields (prefixed with an underscore) in the Metadata field returned by this operation. By default, if Fields is empty, all non-private fields in the Metadata field are returned. If you want the returned Metadata field to contain only specific non-private fields, such as title, pass title here.</p>
     * <p>Default value: empty.</p>
     */
    @NameInMap("Fields")
    public java.util.List<String> fields;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <p>The file ID, which is the FileId returned by the <strong>AddFile</strong> operation. You do not need to pass this field for data query or image Q&amp;A knowledge bases. You must pass this field for document search or audio/video search knowledge bases. You can also obtain the file ID by going to the <strong>Files</strong> tab on the <a href="https://bailian.console.aliyun.com/?tab=app#/data-center">Application Data</a> page and clicking the ID icon next to the file name. You can use the file ID to filter the returned chunks. Default value: empty.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <p>The file ID, which is the FileId returned by the <strong>AddFile</strong> operation. You do not need to pass this field for data query or image Q&amp;A knowledge bases. You must pass this field for document search knowledge bases. You can also obtain the file ID by going to the <strong>Files</strong> tab on the <a href="https://modelstudio.console.alibabacloud.com/?tab=app#/data-center">Application Data</a> page and clicking the ID icon next to the file name. You can use the file ID to filter the returned chunks. Default value: empty.</p>
     * 
     * <strong>example:</strong>
     * <p>file_5f03dfea56da4050ab68d61871fc4cb3_xxxxxxxx</p>
     */
    @NameInMap("FileId")
    public String fileId;

    /**
     * <p>This field is the file ID field in the legacy Alibaba Cloud Model Studio SDK. Its usage and default value are exactly the same as those of the FileId field. If you use the Alibaba Cloud Model Studio SDK of the following versions or later, we recommend that you use the FileId field to specify the file ID. If you use the Swift Alibaba Cloud Model Studio SDK, continue to use this field.</p>
     * <ul>
     * <li>Java (asynchronous): 1.0.18</li>
     * <li>Java: 1.10.2</li>
     * <li>TypeScript: 1.10.2</li>
     * <li>Go: 1.10.2</li>
     * <li>PHP: 1.10.2</li>
     * <li>Python: 1.10.2</li>
     * <li>C#: 1.10.2</li>
     * <li>C++: 1.10.17</li>
     * </ul>
     * <blockquote>
     * <p><strong>How to check the Alibaba Cloud Model Studio SDK version</strong>: Go to the &lt;props=&quot;china&quot;&gt;<a href="https://api.aliyun.com/api-tools/sdk/bailian?version=2023-12-29">Alibaba Cloud Model Studio SDK Center</a>&lt;props=&quot;intl&quot;&gt;<a href="https://api.alibabacloud.com/api-tools/sdk/bailian?version=2023-12-29">Alibaba Cloud Model Studio SDK Center</a>, click <strong>Install</strong> in the left-side navigation pane, select <strong>2023-12-29</strong> for the API version, select your programming language, and then click <strong>Historical Versions</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>file_5f03dfea56da4050ab68d61871fc4cb3_xxxxxxxx</p>
     */
    @NameInMap("Filed")
    public String filed;

    /**
     * <p>The knowledge base ID, which is the Data.Id returned by the <strong>CreateIndex</strong> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>otoru9xxxx</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>The page number to query. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNum")
    public Integer pageNum;

    /**
     * <p>Specifies the number of text chunks to display per page in a paging query. Maximum value: 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static ListChunksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListChunksRequest self = new ListChunksRequest();
        return TeaModel.build(map, self);
    }

    public ListChunksRequest setFields(java.util.List<String> fields) {
        this.fields = fields;
        return this;
    }
    public java.util.List<String> getFields() {
        return this.fields;
    }

    public ListChunksRequest setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }
    public String getFileId() {
        return this.fileId;
    }

    public ListChunksRequest setFiled(String filed) {
        this.filed = filed;
        return this;
    }
    public String getFiled() {
        return this.filed;
    }

    public ListChunksRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public ListChunksRequest setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        return this;
    }
    public Integer getPageNum() {
        return this.pageNum;
    }

    public ListChunksRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
