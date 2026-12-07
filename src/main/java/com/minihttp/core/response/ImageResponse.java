package com.minihttp.core.response;

import com.minihttp.core.route.annotation.Header;
import com.minihttp.packet.HttpResponse;
import com.minihttp.packet.protocol.ContentType;
import com.minihttp.packet.protocol.HttpHeaderField;
import com.minihttp.packet.protocol.HttpStatus;
import com.minihttp.packet.protocol.HttpVersion;
import com.minihttp.packet.structure.DefaultHttpBody;
import com.minihttp.packet.structure.DefaultHttpHeader;
import com.minihttp.packet.structure.HttpBody;
import com.minihttp.packet.structure.HttpHeader;
import lombok.NonNull;

public class ImageResponse extends HttpResponse {
    public ImageResponse(@NonNull HttpVersion version,
                         @NonNull HttpHeader header,
                         @NonNull HttpBody body,
                         @NonNull HttpStatus status) {
        super(version, header, body, status);
    }

    private ImageResponse(@NonNull HttpStatus status,
                          @NonNull ContentType type,
                          byte[] rawData) {
        HttpHeader imgHeader = new DefaultHttpHeader();
        imgHeader.add(HttpHeaderField.CONTENT_TYPE, type.headerValue());

        HttpBody imgBody = new DefaultHttpBody();
        imgBody.set(rawData);
        super(HttpVersion.HTTP_1_1, imgHeader, imgBody, status);
    }

    public static ImageResponse PngResponse(@NonNull HttpStatus status, byte[] rawPng) {
        return new ImageResponse(status, ContentType.IMAGE_PNG, rawPng);
    }

    public static ImageResponse JpegResponse(@NonNull HttpStatus status, byte[] rawPng) {
        return new ImageResponse(status, ContentType.IMAGE_JPEG, rawPng);
    }

    public static ImageResponse WebpResponse(@NonNull HttpStatus status, byte[] rawWebp) {
        return new ImageResponse(status, ContentType.IMAGE_WEBP, rawWebp);
    }
}
