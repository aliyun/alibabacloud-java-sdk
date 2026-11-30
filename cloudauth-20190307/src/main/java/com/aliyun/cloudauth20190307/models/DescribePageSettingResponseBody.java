// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth20190307.models;

import com.aliyun.tea.*;

public class DescribePageSettingResponseBody extends TeaModel {
    /**
     * <p>The failure reasons.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *             &quot;1&quot;: &quot;Verification passed&quot;,
     *             &quot;2&quot;: &quot;Verification failed. Reason: Real-name verification failed.&quot;,
     *             &quot;3&quot;: &quot;Verification failed. Possible reasons: 1. The ID card photo is blurry or the lighting makes the text unrecognizable; 2. The information in the ID card photo does not match the name of the ID card being verified; 3. The submitted photo is not an ID card photo.&quot;,
     *             &quot;4&quot;: &quot;Verification failed. Possible reasons: 1. The ID card photo is blurry or the lighting makes the text unrecognizable; 2. The information in the ID card photo does not match the ID number being verified; 3. The submitted photo is not an ID card photo.&quot;,
     *             &quot;5&quot;: &quot;Verification failed. Possible reason: The ID card has expired or is about to expire.&quot;,
     *             &quot;6&quot;: &quot;Verification failed. Possible reason: The face does not match the photo on the ID card.&quot;,
     *             &quot;7&quot;: &quot;Verification failed. Possible reason: The face does not match the photo from the public security database.&quot;,
     *             &quot;8&quot;: &quot;Verification failed. Possible reasons: 1. The submitted photo is not the original photo of the ID card; 2. No valid ID card photo is submitted.&quot;,
     *             &quot;9&quot;: &quot;Verification failed. Possible reason: The operation is not performed by the account owner.&quot;,
     *             &quot;10&quot;: &quot;Verification failed. Possible reason: The operation is not performed by the same person.&quot;,
     *             &quot;11&quot;: &quot;Verification failed. Possible reasons: 1. The photo from the public security database is missing; 2. The photo format from the public security database is incorrect; 3. No face is detected in the photo from the public security database.&quot;,
     *             &quot;12&quot;: &quot;Verification failed. Possible reason: The public security database is abnormal and comparison cannot be performed.&quot;
     *         }</p>
     */
    @NameInMap("FailReasons")
    public java.util.Map<String, ?> failReasons;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>C58A8581-6A5B-55F1-B2EF-1CEAC97DA181</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribePageSettingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePageSettingResponseBody self = new DescribePageSettingResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePageSettingResponseBody setFailReasons(java.util.Map<String, ?> failReasons) {
        this.failReasons = failReasons;
        return this;
    }
    public java.util.Map<String, ?> getFailReasons() {
        return this.failReasons;
    }

    public DescribePageSettingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
