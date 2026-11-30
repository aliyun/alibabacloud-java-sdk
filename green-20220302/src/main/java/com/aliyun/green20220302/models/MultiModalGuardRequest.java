// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220302.models;

import com.aliyun.tea.*;

public class MultiModalGuardRequest extends TeaModel {
    /**
     * <p>The moderation service category. Valid values:</p>
     * <ul>
     * <li>query_security_check_pro: Pro edition of AI input content security detection.</li>
     * <li>response_security_check_pro: Pro edition of AI-generated content security detection.</li>
     * <li>img_query_security_check: AIGC input image security detection.</li>
     * <li>img_response_security_check: AIGC output image security detection.</li>
     * <li>text_img_mix_guard: Multimodal (text and image) security detection.</li>
     * <li>file_security_sync_check: AIGC input or output file security detection.</li>
     * <li>text_file_sec_sync_check: Multimodal (text and file) real-time security detection.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>query_security_check_pro</p>
     */
    @NameInMap("Service")
    public String service;

    /**
     * <p>The parameter set required for the moderation service, in JSON string format. The input parameter for text content is content (String), the input parameter for image content is imageUrls (JSONArray), and the input parameter for file content is fileUrls (JSONArray).</p>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li><p>Text:
     * {
     * &quot;content&quot;: &quot;test&quot;
     * }</p>
     * </li>
     * <li><p>Image:
     * {
     * &quot;imageUrls&quot;: [&quot;<a href="https://example.com/image.png%22%5D">https://example.com/image.png&quot;]</a>
     * }</p>
     * </li>
     * <li><p>File:
     * {
     * &quot;fileUrls&quot;: [&quot;<a href="https://example.com/file.pdf%22%5D">https://example.com/file.pdf&quot;]</a>
     * }</p>
     * </li>
     * </ul>
     */
    @NameInMap("ServiceParameters")
    public String serviceParameters;

    public static MultiModalGuardRequest build(java.util.Map<String, ?> map) throws Exception {
        MultiModalGuardRequest self = new MultiModalGuardRequest();
        return TeaModel.build(map, self);
    }

    public MultiModalGuardRequest setService(String service) {
        this.service = service;
        return this;
    }
    public String getService() {
        return this.service;
    }

    public MultiModalGuardRequest setServiceParameters(String serviceParameters) {
        this.serviceParameters = serviceParameters;
        return this;
    }
    public String getServiceParameters() {
        return this.serviceParameters;
    }

}
