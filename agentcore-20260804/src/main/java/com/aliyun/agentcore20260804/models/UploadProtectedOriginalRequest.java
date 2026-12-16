// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalRequest extends TeaModel {
    /**
     * <p>The content is transmitted in Base64 encoding. The decoded original file size ranges from 1 byte to 8 MiB.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UploadProtectedOriginalRequestBody body;

    public static UploadProtectedOriginalRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadProtectedOriginalRequest self = new UploadProtectedOriginalRequest();
        return TeaModel.build(map, self);
    }

    public UploadProtectedOriginalRequest setBody(UploadProtectedOriginalRequestBody body) {
        this.body = body;
        return this;
    }
    public UploadProtectedOriginalRequestBody getBody() {
        return this.body;
    }

    public static class UploadProtectedOriginalRequestBody extends TeaModel {
        /**
         * <p>The standard Base64 encoding of the original bytes of the file.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdA==</p>
         */
        @NameInMap("contentBase64")
        public String contentBase64;

        /**
         * <p>The name and supported extension of the original document.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.txt</p>
         */
        @NameInMap("fileName")
        public String fileName;

        public static UploadProtectedOriginalRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UploadProtectedOriginalRequestBody self = new UploadProtectedOriginalRequestBody();
            return TeaModel.build(map, self);
        }

        public UploadProtectedOriginalRequestBody setContentBase64(String contentBase64) {
            this.contentBase64 = contentBase64;
            return this;
        }
        public String getContentBase64() {
            return this.contentBase64;
        }

        public UploadProtectedOriginalRequestBody setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

    }

}
