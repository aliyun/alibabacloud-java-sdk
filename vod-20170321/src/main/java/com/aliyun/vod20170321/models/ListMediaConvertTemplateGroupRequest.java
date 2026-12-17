// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class ListMediaConvertTemplateGroupRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return on each page. Default value: <strong>30</strong>. Valid values: <strong>1</strong> to <strong>200</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor. You do not need to specify this parameter for the first call. The value is a string in the format of page_N, where N is the page number. You can specify the NextToken value returned in the previous response to obtain the next page. If no NextToken is returned in the response, all data has been read.</p>
     * 
     * <strong>example:</strong>
     * <p>page_2</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListMediaConvertTemplateGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMediaConvertTemplateGroupRequest self = new ListMediaConvertTemplateGroupRequest();
        return TeaModel.build(map, self);
    }

    public ListMediaConvertTemplateGroupRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMediaConvertTemplateGroupRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
