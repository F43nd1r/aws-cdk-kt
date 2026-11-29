package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.Environment

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEnvironment(initializer: @AwsCdkDsl Environment.Builder.() -> Unit = {}): Environment = Environment.Builder().apply(initializer).build()
