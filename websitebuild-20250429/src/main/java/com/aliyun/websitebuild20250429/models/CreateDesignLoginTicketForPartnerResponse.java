// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateDesignLoginTicketForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDesignLoginTicketForPartnerResponseBody body;

    public static CreateDesignLoginTicketForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDesignLoginTicketForPartnerResponse self = new CreateDesignLoginTicketForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public CreateDesignLoginTicketForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDesignLoginTicketForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDesignLoginTicketForPartnerResponse setBody(CreateDesignLoginTicketForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDesignLoginTicketForPartnerResponseBody getBody() {
        return this.body;
    }

}
