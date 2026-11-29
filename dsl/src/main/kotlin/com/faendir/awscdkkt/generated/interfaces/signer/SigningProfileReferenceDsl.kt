package com.faendir.awscdkkt.generated.interfaces.signer

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.signer.SigningProfileReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSigningProfileReference(initializer: @AwsCdkDsl SigningProfileReference.Builder.() -> Unit = {}): SigningProfileReference = SigningProfileReference.Builder().apply(initializer).build()
