// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteEnvTestReportRequest extends TeaModel {
    /**
     * <p>The main business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    /**
     * <p>The ID of the environment survey report.</p>
     * 
     * <strong>example:</strong>
     * <p>123abc</p>
     */
    @NameInMap("TestId")
    public String testId;

    public static DeleteEnvTestReportRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteEnvTestReportRequest self = new DeleteEnvTestReportRequest();
        return TeaModel.build(map, self);
    }

    public DeleteEnvTestReportRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

    public DeleteEnvTestReportRequest setTestId(String testId) {
        this.testId = testId;
        return this;
    }
    public String getTestId() {
        return this.testId;
    }

}
