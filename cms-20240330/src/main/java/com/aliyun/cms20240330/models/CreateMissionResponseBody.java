// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateMissionResponseBody extends TeaModel {
    /**
     * <p>The name of the successfully created long-term task, which is consistent with the name in the request body.</p>
     * 
     * <strong>example:</strong>
     * <p>daily-check</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The unique identifier of the API request, which can be used to locate the call.</p>
     * 
     * <strong>example:</strong>
     * <p>6F93A7B2-51C8-4D6E-9F12-4A76CC92E30B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateMissionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateMissionResponseBody self = new CreateMissionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateMissionResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateMissionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
