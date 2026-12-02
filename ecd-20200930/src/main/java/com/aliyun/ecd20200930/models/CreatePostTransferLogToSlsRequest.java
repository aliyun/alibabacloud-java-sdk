// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreatePostTransferLogToSlsRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>ali-test-project</p>
     */
    @NameInMap("ExistedProjectName")
    public String existedProjectName;

    /**
     * <strong>example:</strong>
     * <p>ali-test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("SlsRegionId")
    public String slsRegionId;

    /**
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("Ttl")
    public Integer ttl;

    public static CreatePostTransferLogToSlsRequest build(java.util.Map<String, ?> map) throws Exception {
        CreatePostTransferLogToSlsRequest self = new CreatePostTransferLogToSlsRequest();
        return TeaModel.build(map, self);
    }

    public CreatePostTransferLogToSlsRequest setExistedProjectName(String existedProjectName) {
        this.existedProjectName = existedProjectName;
        return this;
    }
    public String getExistedProjectName() {
        return this.existedProjectName;
    }

    public CreatePostTransferLogToSlsRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreatePostTransferLogToSlsRequest setSlsRegionId(String slsRegionId) {
        this.slsRegionId = slsRegionId;
        return this;
    }
    public String getSlsRegionId() {
        return this.slsRegionId;
    }

    public CreatePostTransferLogToSlsRequest setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

}
