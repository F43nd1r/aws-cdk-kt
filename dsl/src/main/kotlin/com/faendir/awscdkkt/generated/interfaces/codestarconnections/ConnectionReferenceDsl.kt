package com.faendir.awscdkkt.generated.interfaces.codestarconnections

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.codestarconnections.ConnectionReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildConnectionReference(initializer: @AwsCdkDsl ConnectionReference.Builder.() -> Unit = {}): ConnectionReference = ConnectionReference.Builder().apply(initializer).build()
