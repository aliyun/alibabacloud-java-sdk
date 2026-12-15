// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListSourceModelsRequest extends TeaModel {
    /**
     * <p>The start position of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("offset")
    public Long offset;

    /**
     * <p>The filter keyword for the project name. It is case-insensitive and matches substrings. Passing the full name also yields a match. If not specified, the results are not filtered by project name.</p>
     * 
     * <strong>example:</strong>
     * <p>example-project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The region ID used for exact filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The number of SourceModels to return per page. Valid values: 1 to 500.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("size")
    public Long size;

    public static ListSourceModelsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSourceModelsRequest self = new ListSourceModelsRequest();
        return TeaModel.build(map, self);
    }

    public ListSourceModelsRequest setOffset(Long offset) {
        this.offset = offset;
        return this;
    }
    public Long getOffset() {
        return this.offset;
    }

    public ListSourceModelsRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListSourceModelsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListSourceModelsRequest setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

}
