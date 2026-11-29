package com.faendir.awscdkkt.generated.interfaces.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cognito.UserPoolReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildUserPoolReference(initializer: @AwsCdkDsl UserPoolReference.Builder.() -> Unit = {}): UserPoolReference = UserPoolReference.Builder().apply(initializer).build()
