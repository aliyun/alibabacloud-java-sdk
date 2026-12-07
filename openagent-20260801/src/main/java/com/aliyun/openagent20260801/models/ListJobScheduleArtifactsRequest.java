// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListJobScheduleArtifactsRequest extends TeaModel {
    /**
     * <p>Filters artifacts by file type. Separate multiple types with commas. Valid values: image, document, spreadsheet, ppt, html, code, and other. If you do not specify this parameter or leave it empty, artifacts are not filtered by type.</p>
     * 
     * <strong>example:</strong>
     * <p>document,spreadsheet</p>
     */
    @NameInMap("fileTypes")
    public String fileTypes;

    /**
     * <p>Filters artifacts by a literal substring of the actual file name. The path and source name are not matched. Maximum length: 1024 characters. If you do not specify this parameter or specify an empty string, artifacts are not filtered by file name.</p>
     * 
     * <strong>example:</strong>
     * <p>report</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of entries to return on a single page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor. Maximum length: 2048 characters. Do not specify this parameter for the first query. For subsequent queries, keep the filter conditions unchanged and pass the non-empty nextToken returned in the response of the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListJobScheduleArtifactsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListJobScheduleArtifactsRequest self = new ListJobScheduleArtifactsRequest();
        return TeaModel.build(map, self);
    }

    public ListJobScheduleArtifactsRequest setFileTypes(String fileTypes) {
        this.fileTypes = fileTypes;
        return this;
    }
    public String getFileTypes() {
        return this.fileTypes;
    }

    public ListJobScheduleArtifactsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListJobScheduleArtifactsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListJobScheduleArtifactsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
