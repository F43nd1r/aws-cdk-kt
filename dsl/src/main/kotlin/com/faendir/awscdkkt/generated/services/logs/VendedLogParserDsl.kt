package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.logs.VendedLogParser

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildVendedLogParser(initializer: @AwsCdkDsl VendedLogParser.Builder.() -> Unit = {}): VendedLogParser = VendedLogParser.Builder.create().apply(initializer).build()
