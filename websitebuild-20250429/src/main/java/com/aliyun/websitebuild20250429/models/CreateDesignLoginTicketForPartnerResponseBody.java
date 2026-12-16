// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateDesignLoginTicketForPartnerResponseBody extends TeaModel {
    /**
     * <p>The short-term password-free login information for the designer returned when the link is successfully issued.</p>
     */
    @NameInMap("Module")
    public CreateDesignLoginTicketForPartnerResponseBodyModule module;

    /**
     * <p>The unique identifier of the current OpenAPI request. This ID is used for log troubleshooting and joint debugging.</p>
     * 
     * <strong>example:</strong>
     * <p>4F795B1E-6214-4B2F-8D98-308C1CD0A6DA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateDesignLoginTicketForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDesignLoginTicketForPartnerResponseBody self = new CreateDesignLoginTicketForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDesignLoginTicketForPartnerResponseBody setModule(CreateDesignLoginTicketForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public CreateDesignLoginTicketForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public CreateDesignLoginTicketForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateDesignLoginTicketForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>The complete HTTPS password-free login URL of the designer workbench, which includes a short-term ticket. This URL is used for direct browser redirection. Do not record the original URL in logs.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://workbench.example.com/wxz/launch?website_ticket=demo-only-design-ticket&siteId=WS20261218000000000001">https://workbench.example.com/wxz/launch?website_ticket=demo-only-design-ticket&amp;siteId=WS20261218000000000001</a></p>
         */
        @NameInMap("LoginUrl")
        public String loginUrl;

        public static CreateDesignLoginTicketForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            CreateDesignLoginTicketForPartnerResponseBodyModule self = new CreateDesignLoginTicketForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public CreateDesignLoginTicketForPartnerResponseBodyModule setLoginUrl(String loginUrl) {
            this.loginUrl = loginUrl;
            return this;
        }
        public String getLoginUrl() {
            return this.loginUrl;
        }

    }

}
