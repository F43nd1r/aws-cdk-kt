package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.logs.ParserProcessor

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildParserProcessor(initializer: @AwsCdkDsl ParserProcessor.Builder.() -> Unit = {}): ParserProcessor = ParserProcessor.Builder.create().apply(initializer).build()
