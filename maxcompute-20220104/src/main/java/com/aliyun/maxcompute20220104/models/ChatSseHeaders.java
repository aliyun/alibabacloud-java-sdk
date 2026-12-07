// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ChatSseHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The credential used to verify the AccessKey identity ownership. This parameter is automatically injected by the POP gateway when forwarding requests. Callers do not need to specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>auto-injected-by-pop</p>
     */
    @NameInMap("AkProven")
    public String akProven;

    /**
     * <p>The language of the reply. Valid values: zh-CN (default, Chinese) and en (English). Language values starting with en are processed as English. Values such as zh, zh-CN, zh-Hans, and zh-SG are processed as Chinese. Other values fall back to Chinese.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("x-acs-accept-language")
    public String xAcsAcceptLanguage;

    public static ChatSseHeaders build(java.util.Map<String, ?> map) throws Exception {
        ChatSseHeaders self = new ChatSseHeaders();
        return TeaModel.build(map, self);
    }

    public ChatSseHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public ChatSseHeaders setAkProven(String akProven) {
        this.akProven = akProven;
        return this;
    }
    public String getAkProven() {
        return this.akProven;
    }

    public ChatSseHeaders setXAcsAcceptLanguage(String xAcsAcceptLanguage) {
        this.xAcsAcceptLanguage = xAcsAcceptLanguage;
        return this;
    }
    public String getXAcsAcceptLanguage() {
        return this.xAcsAcceptLanguage;
    }

}
